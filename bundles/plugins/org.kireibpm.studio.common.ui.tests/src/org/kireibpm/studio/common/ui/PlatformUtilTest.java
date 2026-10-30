package org.kireibpm.studio.common.ui;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.Test;

public class PlatformUtilTest {

    @Test
    public void shouldRecognizeKireiCommunityProduct() {
        assertThat(PlatformUtil.isACommunityBonitaProduct("org.kireibpm.studio.product")).isTrue();
    }

    @Test
    public void shouldNotRecognizeBonitaEnterpriseProductAsCommunity() {
        assertThat(PlatformUtil.isACommunityBonitaProduct("org.bonitasoft.studioEx.product")).isFalse();
    }
}