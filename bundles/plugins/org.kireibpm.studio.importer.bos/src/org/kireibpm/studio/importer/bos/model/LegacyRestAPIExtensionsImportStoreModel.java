package org.kireibpm.studio.importer.bos.model;

import org.kireibpm.studio.common.repository.model.IRepositoryFileStore;
import org.kireibpm.studio.common.repository.model.IRepositoryStore;

public class LegacyRestAPIExtensionsImportStoreModel extends ImportStoreModel {

    public LegacyRestAPIExtensionsImportStoreModel(String folderPath,
            IRepositoryStore<IRepositoryFileStore> repositoryStore) {
        super(folderPath, repositoryStore);
    }
    
}
