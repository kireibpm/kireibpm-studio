package org.kireibpm.studio.common.repository.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.File;

import org.eclipse.core.resources.IResource;
import org.eclipse.core.runtime.IPath;
import org.junit.jupiter.api.Test;

class RepositoryFileStoreHelperTest {

    @Test
    void shouldOpenFileStore() {
        IRepositoryFileStore<?> fileStore = mock(IRepositoryFileStore.class);

        RepositoryFileStoreHelper.open(fileStore);

        verify(fileStore).open();
    }

    @Test
    void shouldReturnResourcePath() {
        IRepositoryFileStore<?> fileStore = mock(IRepositoryFileStore.class);
        IResource resource = mock(IResource.class);
        IPath location = mock(IPath.class);
        File file = new File("resource.xml");
        when(fileStore.getResource()).thenReturn(resource);
        when(resource.getLocation()).thenReturn(location);
        when(location.toFile()).thenReturn(file);

        assertThat(RepositoryFileStoreHelper.getResourcePath(fileStore)).isEqualTo(file.toPath());
    }
}