package org.kireibpm.studio.common.repository.model;

import java.nio.file.Path;

public final class RepositoryFileStoreHelper {

    private RepositoryFileStoreHelper() {
    }

    public static void open(IRepositoryFileStore<?> fileStore) {
        fileStore.open();
    }

    public static Path getResourcePath(IRepositoryFileStore<?> fileStore) {
        return fileStore.getResource().getLocation().toFile().toPath();
    }
}