/**
 * Copyright (C) 2012-2015 Bonitasoft S.A.
 * BonitaSoft, 32 rue Gustave Eiffel - 38000 Grenoble
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 2.0 of the License, or
 * (at your option) any later version.
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <http://www.gnu.org/licenses/>.
 */
package org.bonitasoft.studio.engine.expression;

import java.util.ArrayList;
import java.util.List;

import org.bonitasoft.bpm.connector.model.definition.Output;
import org.bonitasoft.bpm.model.expression.ListExpression;
import org.bonitasoft.bpm.model.expression.Operation;
import org.bonitasoft.bpm.model.expression.TableExpression;
import org.bonitasoft.bpm.model.parameter.Parameter;
import org.bonitasoft.bpm.model.process.BusinessObjectData;
import org.bonitasoft.bpm.model.process.ContractInput;
import org.bonitasoft.bpm.model.process.Data;
import org.bonitasoft.bpm.model.process.Document;
import org.bonitasoft.bpm.model.process.util.DataUtil;
import org.bonitasoft.bpm.model.util.ExpressionConstants;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.kireibpm.engine.expression.Expression;
import org.kireibpm.engine.expression.ExpressionBuilder;
import org.kireibpm.engine.expression.ExpressionType;
import org.kireibpm.engine.expression.InvalidExpressionException;
import org.kireibpm.engine.operation.LeftOperand;
import org.kireibpm.engine.operation.LeftOperandBuilder;
import org.kireibpm.engine.operation.OperationBuilder;
import org.kireibpm.engine.operation.OperatorType;

public final class EngineExpressionUtil {

    public static final String PAGEFLOW_DATASOURCE = "PAGEFLOW";

    private static List<EngineExpressionConverter> converters;

    private EngineExpressionUtil() {
    }

    public static org.kireibpm.engine.operation.Operation createOperation(final Operation operation)
            throws InvalidExpressionException {
        return createOperation(operation, createLeftOperand(operation.getLeftOperand()));
    }

    public static org.kireibpm.engine.operation.Operation createOperation(final Operation operation,
            final boolean isExternal) throws InvalidExpressionException {
        return createOperation(operation, createLeftOperand(operation.getLeftOperand(), isExternal));
    }

    public static org.kireibpm.engine.operation.Operation createOperation(final Operation operation,
            final LeftOperand leftOperand) throws InvalidExpressionException {
        final OperationBuilder builder = new OperationBuilder();
        builder.createNewInstance();
        builder.setType(getEngineOperator(operation));
        builder.setOperator(operation.getOperator().getExpression());
        final EList<String> operatorInputTypes = operation.getOperator().getInputTypes();
        if (!operatorInputTypes.isEmpty()) {
            builder.setOperatorInputType(operatorInputTypes.get(0));
        }
        builder.setRightOperand(createExpression(operation.getRightOperand()));
        builder.setLeftOperand(leftOperand);
        return builder.done();
    }

    public static OperatorType getEngineOperator(final Operation operation) {
        return getEngineOperator(operation.getOperator().getType());
    }

    @SuppressWarnings("deprecation")
    public static OperatorType getEngineOperator(final String type) {
        if (OperatorType.DOCUMENT_CREATE_UPDATE.name().equals(type)) {
            return OperatorType.ASSIGNMENT;
        }
        if (ExpressionConstants.SET_LIST_DOCUMENT_OPERATOR.equals(type)) {
            return OperatorType.ASSIGNMENT;
        }
        if (OperatorType.STRING_INDEX.name().equals(type)) {
            return OperatorType.ASSIGNMENT;
        }
        if (ExpressionConstants.CREATE_BUSINESS_DATA_OPERATOR.equals(type)) {
            return OperatorType.ASSIGNMENT;
        }
        if (ExpressionConstants.BUSINESS_DATA_JAVA_SETTER_OPERATOR.equals(type)) {
            return OperatorType.JAVA_METHOD;
        }
        if (ExpressionConstants.ATTACH_EXISTING_BUSINESS_DATA.equals(type)) {
            return OperatorType.ASSIGNMENT;
        }
        return OperatorType.valueOf(type);
    }

    public static LeftOperand createLeftOperand(final org.bonitasoft.bpm.model.expression.Expression leftOperand) {
        return createLeftOperand(leftOperand, false);
    }

    public static LeftOperand createLeftOperand(final org.bonitasoft.bpm.model.expression.Expression leftOperand,
            final boolean isExternal) {
        final LeftOperandBuilder builder = new LeftOperandBuilder();
        builder.createNewInstance();
        builder.setName(leftOperand.getName());
        builder.setType(getLeftOperandType(leftOperand, isExternal));
        return builder.done();
    }

    public static String getLeftOperandType(final org.bonitasoft.bpm.model.expression.Expression leftOperand,
            final boolean external) {
        if (external) {
            return ExpressionConstants.LEFT_OPERAND_EXTERNAL_DATA;
        }
        final String leftOperandType = leftOperand.getType();
        if (ExpressionConstants.DOCUMENT_TYPE.equals(leftOperandType)
                || ExpressionConstants.DOCUMENT_REF_TYPE.equals(leftOperandType)) {
            return getLeftOperandDocumentType(leftOperand);
        }
        if (ExpressionConstants.VARIABLE_TYPE.equals(leftOperandType)) {
            return getLeftOperandVariableType(leftOperand, external);
        }
        if (ExpressionConstants.SEARCH_INDEX_TYPE.equals(leftOperandType)) {
            return ExpressionConstants.LEFT_OPERAND_SEARCH_INDEX;
        }
        return leftOperand.getType();
    }

    public static Expression createExpression(final org.bonitasoft.bpm.model.expression.AbstractExpression expression)
            throws InvalidExpressionException {
        if (expression == null) {
            return null;
        }
        if (expression instanceof org.bonitasoft.bpm.model.expression.Expression) {
            return buildSimpleEngineExpressionWithName(
                    ((org.bonitasoft.bpm.model.expression.Expression) expression).getName(),
                    (org.bonitasoft.bpm.model.expression.Expression) expression);
        }
        if (expression instanceof ListExpression) {
            return buildListEngineExpression(expression);
        }
        if (expression instanceof TableExpression) {
            return buildTableEngineExpression(expression);
        }
        throw new IllegalArgumentException("Unsupported expression convertion");
    }

    public static Expression createVariableExpression(final Data element) throws InvalidExpressionException {
        final String datasourceId = element.getDatasourceId();
        ExpressionType type = ExpressionType.TYPE_VARIABLE;
        if (element instanceof BusinessObjectData) {
            type = ExpressionType.TYPE_BUSINESS_DATA;
        }
        if (PAGEFLOW_DATASOURCE.equals(datasourceId)) {
            type = ExpressionType.TYPE_INPUT;
        }
        if (element.isTransient()) {
            type = ExpressionType.TYPE_TRANSIENT_VARIABLE;
        }
        final ExpressionBuilder exp = new ExpressionBuilder();
        exp.createNewInstance(element.getName());
        exp.setContent(element.getName());
        exp.setExpressionType(type);
        exp.setReturnType(DataUtil.getTechnicalTypeFor(element));
        return exp.done();
    }

    protected static Expression buildTableEngineExpression(
            final org.bonitasoft.bpm.model.expression.AbstractExpression expression) throws InvalidExpressionException {
        final ExpressionBuilder exp = new ExpressionBuilder();
        final List<List<Expression>> expressions = new ArrayList<>();
        final StringBuilder expressionNames = new StringBuilder(
                "Table of expression containing the following expressions: [");
        for (final ListExpression listExpression : ((TableExpression) expression).getExpressions()) {
            final List<Expression> engineExpressionList = new ArrayList<>();
            expressionNames.append("(");
            for (final org.bonitasoft.bpm.model.expression.Expression simpleExpression : listExpression
                    .getExpressions()) {
                final Expression createdExpression = createExpression(simpleExpression);
                if (createdExpression != null) {
                    engineExpressionList.add(createdExpression);
                    expressionNames.append(createdExpression.getName());
                    expressionNames.append(",");
                }
            }
            expressionNames.append(")");
            expressions.add(engineExpressionList);
        }
        expressionNames.append("].");
        return exp.createListOfListExpression(expressionNames.toString(), expressions);
    }

    protected static Expression buildListEngineExpression(
            final org.bonitasoft.bpm.model.expression.AbstractExpression expression) throws InvalidExpressionException {
        final ExpressionBuilder exp = new ExpressionBuilder();
        final List<Expression> expressions = new ArrayList<>();
        final StringBuilder expressionNames = new StringBuilder(
                "List of expression containing the following expressions: (");
        for (final org.bonitasoft.bpm.model.expression.Expression simpleExpression : ((ListExpression) expression)
                .getExpressions()) {
            final Expression createdExpression = createExpression(simpleExpression);
            if (createdExpression != null) {
                expressions.add(createdExpression);
                expressionNames.append(createdExpression.getName());
                expressionNames.append(",");
            } else {
                final Expression nullExpression = createNullExpression();
                expressions.add(nullExpression);
                expressionNames.append(nullExpression.getName());
                expressionNames.append(",");
            }
        }
        expressionNames.append(").");
        return exp.createListExpression(expressionNames.toString(), expressions);
    }

    private static Expression buildSimpleEngineExpressionWithName(String name,
            final org.bonitasoft.bpm.model.expression.Expression expression) throws InvalidExpressionException {
        final ExpressionBuilder expressionBuilder = new ExpressionBuilder();
        if (name == null || name.isEmpty()) {
            name = expression.getName();
            if (name == null || name.isEmpty()) {
                name = "<empty-name>";
            }
        }
        return buildSimpleEngineExpression(expressionBuilder.createNewInstance(name), expression);
    }

    private static Expression buildSimpleEngineExpression(final ExpressionBuilder expressionBuilder,
            final org.bonitasoft.bpm.model.expression.Expression expression) throws InvalidExpressionException {
        if (!expression.hasContent()) {
            return null;
        }
        final EngineExpressionConverter converter = getConverter(expression);
        if (converter != null) {
            return converter.convert(expression);
        }
        final String type = expression.getType();
        if (ExpressionConstants.PATTERN_TYPE.equals(type)) {
            return createPatternExpression(expressionBuilder, expression);
        }
        if (ExpressionConstants.DOCUMENT_TYPE.equals(type)) {
            return createDocumentReferenceExpression(expressionBuilder, expression);
        }
        if (ExpressionConstants.DOCUMENT_LIST_TYPE.equals(type)) {
            return expressionBuilder.createDocumentListExpression(expression.getName());
        }
        if (ExpressionConstants.DOCUMENT_REF_TYPE.equals(type)) {
            return createEngineExpressionForDocumentRef(expressionBuilder, expression);
        }
        if (ExpressionConstants.XPATH_TYPE.equals(type)) {
            return createXPathExpression(expressionBuilder, expression);
        }
        if (ExpressionConstants.QUERY_TYPE.equals(type)) {
            return createQueryExpression(expressionBuilder, expression);
        }
        expressionBuilder.setContent(expression.getContent().replace("\r", "\n"));
        final ExpressionType engineExpressionType = toEngineExpressionType(expression);
        expressionBuilder.setExpressionType(engineExpressionType);
        expressionBuilder.setInterpreter(
                ExpressionType.TYPE_READ_ONLY_SCRIPT.equals(engineExpressionType) ? expression.getInterpreter() : "");
        expressionBuilder.setReturnType(expression.getReturnType());
        expressionBuilder.setDependencies(createDependenciesList(expression));
        return expressionBuilder.done();
    }

    private static Expression createPatternExpression(final ExpressionBuilder exp,
            final org.bonitasoft.bpm.model.expression.Expression simpleExpression) throws InvalidExpressionException {
        exp.createNewInstance("<pattern-expression>");
        exp.setContent(simpleExpression.getContent());
        final ExpressionType engineExpressionType = toEngineExpressionType(simpleExpression);
        exp.setExpressionType(engineExpressionType);
        if (ExpressionType.TYPE_READ_ONLY_SCRIPT == engineExpressionType) {
            exp.setInterpreter(simpleExpression.getInterpreter());
        } else {
            exp.setInterpreter("");
        }
        exp.setReturnType(simpleExpression.getReturnType());
        final List<Expression> dependenciesList = createDependenciesList(simpleExpression);
        final List<Expression> toRemove = new ArrayList<>();
        for (final Expression expression : dependenciesList) {
            if (!simpleExpression.getContent().contains("${" + expression.getName() + "}")) {
                toRemove.add(expression);
            }
        }
        dependenciesList.removeAll(toRemove);
        exp.setDependencies(dependenciesList);
        return exp.done();
    }

    private static Expression createDocumentReferenceExpression(final ExpressionBuilder expressionBuilder,
            final org.bonitasoft.bpm.model.expression.Expression expression) throws InvalidExpressionException {
        final EList<EObject> referencedElements = expression.getReferencedElements();
        if (!referencedElements.isEmpty()) {
            final Document document = (Document) referencedElements.get(0);
            if (document.isMultiple()) {
                return expressionBuilder.createDocumentListExpression(expression.getName());
            }
        }
        return expressionBuilder.createDocumentReferenceExpression(expression.getName());
    }

    private static Expression createEngineExpressionForDocumentRef(final ExpressionBuilder expressionBuilder,
            final org.bonitasoft.bpm.model.expression.Expression expression) throws InvalidExpressionException {
        final String content = expression.getContent();
        final EList<EObject> referencedElements = expression.getReferencedElements();
        if (!referencedElements.isEmpty()) {
            final EObject referencedElement = referencedElements.get(0);
            if (referencedElement instanceof Document && ((Document) referencedElement).isMultiple()) {
                return expressionBuilder.createDocumentListExpression(expression.getName());
            }
        }
        return createConstantExpression(content, content, String.class.getName());
    }

    private static Expression createQueryExpression(final ExpressionBuilder expressionBuilder,
            final org.bonitasoft.bpm.model.expression.Expression simpleExpression) throws InvalidExpressionException {
        final List<Expression> dependencies = new ArrayList<>();
        for (final EObject param : simpleExpression.getReferencedElements()) {
            if (param instanceof org.bonitasoft.bpm.model.expression.Expression) {
                final EList<EObject> referencedElements = ((org.bonitasoft.bpm.model.expression.Expression) param)
                        .getReferencedElements();
                if (!referencedElements.isEmpty()) {
                    final Expression paramExpression = buildSimpleEngineExpressionWithName(
                            ((org.bonitasoft.bpm.model.expression.Expression) param).getName(),
                            (org.bonitasoft.bpm.model.expression.Expression) referencedElements.get(0));
                    if (paramExpression != null) {
                        dependencies.add(paramExpression);
                    }
                }
            }
        }
        return expressionBuilder.createQueryBusinessDataExpression(simpleExpression.getName(),
                simpleExpression.getName(), simpleExpression.getReturnType(),
                dependencies.toArray(new Expression[dependencies.size()]));
    }

    private static Expression createXPathExpression(final ExpressionBuilder exp,
            final org.bonitasoft.bpm.model.expression.Expression expression) throws InvalidExpressionException {
        exp.createNewInstance(expression.getName()).setExpressionType(ExpressionType.TYPE_XPATH_READ)
                .setContent(expression.getContent());
        exp.setReturnType(expression.getReturnType());
        exp.setDependencies(createDependenciesList(expression));
        return exp.done();
    }

    private static List<Expression> createDependenciesList(
            final org.bonitasoft.bpm.model.expression.Expression expression) throws InvalidExpressionException {
        final List<Expression> result = new ArrayList<>();
        if (expression.getType().equals(ExpressionConstants.SCRIPT_TYPE)
                || expression.getType().equals(ExpressionConstants.PATTERN_TYPE)
                || expression.getType().equals(ExpressionConstants.JAVA_TYPE)
                || expression.getType().equals(ExpressionConstants.XPATH_TYPE)) {
            final ExpressionBuilder expBuilder = new ExpressionBuilder();
            for (final EObject element : expression.getReferencedElements()) {
                addDependencyExpression(result, expBuilder, element);
            }
        }
        return result;
    }

    private static void addDependencyExpression(final List<Expression> result, final ExpressionBuilder expBuilder,
            final EObject element) throws InvalidExpressionException {
        if (element instanceof Data) {
            result.add(createVariableExpression((Data) element));
        } else if (element instanceof Output) {
            result.add(createConnectorOutputExpression((Output) element));
        } else if (element instanceof Parameter) {
            result.add(createParameterExpression((Parameter) element));
        } else if (element instanceof org.bonitasoft.bpm.model.expression.Expression) {
            result.add(createExpression((org.bonitasoft.bpm.model.expression.Expression) element));
        } else if (element instanceof Document) {
            if (((Document) element).isMultiple()) {
                result.add(expBuilder.createDocumentListExpression(((Document) element).getName()));
            } else {
                result.add(expBuilder.createDocumentReferenceExpression(((Document) element).getName()));
            }
        } else if (element instanceof ContractInput) {
            result.add(expBuilder.createContractInputExpression(((ContractInput) element).getName(),
                    getContractInputReturnType((ContractInput) element)));
        }
    }

    private static String getContractInputReturnType(final ContractInput input) {
        if (input == null) {
            return null;
        }
        String returnType = input.getJavaType();
        if (input.isMultiple()) {
            return List.class.getName();
        }
        return returnType;
    }

    private static Expression createParameterExpression(final Parameter parameter) throws InvalidExpressionException {
        final ExpressionBuilder exp = new ExpressionBuilder();
        exp.createNewInstance(parameter.getName());
        exp.setContent(parameter.getName());
        exp.setExpressionType(ExpressionType.TYPE_PARAMETER);
        exp.setReturnType(parameter.getTypeClassname());
        return exp.done();
    }

    private static Expression createConnectorOutputExpression(final Output element) throws InvalidExpressionException {
        final ExpressionBuilder exp = new ExpressionBuilder();
        exp.createNewInstance(element.getName());
        exp.setContent(element.getName());
        exp.setExpressionType(ExpressionType.TYPE_INPUT);
        exp.setReturnType(element.getType());
        return exp.done();
    }

    private static Expression createNullExpression() throws InvalidExpressionException {
        return new ExpressionBuilder().createGroovyScriptExpression("ExpressionNotDefinedSetAsNull", "null",
                Object.class.getName());
    }

    private static Expression createConstantExpression(final String name, final String content, final String returnType)
            throws InvalidExpressionException {
        final ExpressionBuilder exp = new ExpressionBuilder();
        exp.createNewInstance(name);
        exp.setContent(content);
        exp.setExpressionType(ExpressionType.TYPE_CONSTANT);
        exp.setReturnType(returnType);
        return exp.done();
    }

    static ExpressionType toEngineExpressionType(final org.bonitasoft.bpm.model.expression.Expression expression) {
        final String type = expression.getType();
        if (ExpressionConstants.CONNECTOR_OUTPUT_TYPE.equals(type)) {
            return ExpressionType.TYPE_INPUT;
        }
        if (ExpressionConstants.DOCUMENT_REF_TYPE.equals(type)) {
            return toEngineExpressionTypeForDocumentRef(expression);
        }
        if (ExpressionConstants.MULTIINSTANCE_ITERATOR_TYPE.equals(type)) {
            return ExpressionType.TYPE_VARIABLE;
        }
        if (ExpressionConstants.VARIABLE_TYPE.equals(type) && !expression.getReferencedElements().isEmpty()) {
            final EObject reference = expression.getReferencedElements().get(0);
            if (!(reference instanceof Data)) {
                throw new IllegalArgumentException(String.format(
                        "Incompatible expression type found. Expecting a %s but found a %s for expression %s",
                        Data.class.getSimpleName(), reference.getClass().getSimpleName(), expression.getName()));
            }
            final Data data = (Data) reference;
            final String ds = data.getDatasourceId();
            if (PAGEFLOW_DATASOURCE.equals(ds)) {
                return ExpressionType.TYPE_INPUT;
            }
            if (data.isTransient()) {
                return ExpressionType.TYPE_TRANSIENT_VARIABLE;
            }
            if (data instanceof BusinessObjectData) {
                return ExpressionType.TYPE_BUSINESS_DATA;
            }
        }
        return ExpressionType.valueOf(expression.getType());
    }

    private static ExpressionType toEngineExpressionTypeForDocumentRef(
            final org.bonitasoft.bpm.model.expression.Expression expression) {
        if (!expression.getReferencedElements().isEmpty()) {
            final EObject referencedElement = expression.getReferencedElements().get(0);
            if (referencedElement instanceof Document && ((Document) referencedElement).isMultiple()) {
                return ExpressionType.TYPE_DOCUMENT_LIST;
            }
        }
        return ExpressionType.TYPE_CONSTANT;
    }

    private static String getLeftOperandDocumentType(final org.bonitasoft.bpm.model.expression.Expression leftOperand) {
        if (!leftOperand.getReferencedElements().isEmpty()) {
            final EObject referencedElement = leftOperand.getReferencedElements().get(0);
            if (referencedElement instanceof Document) {
                if (((Document) referencedElement).isMultiple()) {
                    return ExpressionConstants.LEFT_OPERAND_DOCUMENT_LIST;
                }
                return ExpressionConstants.LEFT_OPERAND_DOCUMENT;
            }
        }
        return ExpressionConstants.LEFT_OPERAND_DOCUMENT;
    }

    private static String getLeftOperandVariableType(final org.bonitasoft.bpm.model.expression.Expression leftOperand,
            final boolean external) {
        final EList<EObject> referencedElements = leftOperand.getReferencedElements();
        if (referencedElements != null && !referencedElements.isEmpty()) {
            final EObject referencedElement = referencedElements.get(0);
            if (referencedElement instanceof Data) {
                final Data data = (Data) referencedElement;
                if (data.isTransient()) {
                    return ExpressionConstants.LEFT_OPERAND_TRANSIENT_DATA;
                }
                if (data instanceof BusinessObjectData) {
                    return ExpressionConstants.LEFT_OPERAND_BUSINESS_DATA;
                }
                if (external || PAGEFLOW_DATASOURCE.equals(data.getDatasourceId())) {
                    return ExpressionConstants.LEFT_OPERAND_EXTERNAL_DATA;
                }
            }
        }
        return ExpressionConstants.LEFT_OPERAND_DATA;
    }

    private static EngineExpressionConverter getConverter(
            final org.bonitasoft.bpm.model.expression.Expression expression) {
        if (converters == null) {
            converters = new ArrayList<>();
            converters.add(new ComparisonExpressionConverter());
        }
        for (final EngineExpressionConverter converter : converters) {
            if (converter.appliesTo(expression)) {
                return converter;
            }
        }
        return null;
    }

    private interface EngineExpressionConverter {

        boolean appliesTo(org.bonitasoft.bpm.model.expression.Expression expression);

        Expression convert(org.bonitasoft.bpm.model.expression.Expression expression) throws InvalidExpressionException;
    }

    private static class ComparisonExpressionConverter implements EngineExpressionConverter {

        @Override
        public boolean appliesTo(final org.bonitasoft.bpm.model.expression.Expression expression) {
            return expression != null && ExpressionConstants.CONDITION_TYPE.equals(expression.getType());
        }

        @Override
        public Expression convert(final org.bonitasoft.bpm.model.expression.Expression expression)
                throws InvalidExpressionException {
            final org.bonitasoft.bpm.model.expression.Expression groovyExpression = EcoreUtil.copy(expression);
            groovyExpression.setName(getExpressionName(expression));
            groovyExpression.setType(ExpressionConstants.SCRIPT_TYPE);
            groovyExpression.setInterpreter(ExpressionConstants.GROOVY);
            return EngineExpressionUtil.createExpression(groovyExpression);
        }

        private String getExpressionName(final org.bonitasoft.bpm.model.expression.Expression expression) {
            String name = expression.getName();
            if (name == null || name.isEmpty()) {
                name = "<empty-name>";
            }
            return name;
        }
    }
}