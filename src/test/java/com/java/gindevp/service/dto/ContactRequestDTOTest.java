package com.java.gindevp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ContactRequestDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ContactRequestDTO.class);
        ContactRequestDTO contactRequestDTO1 = new ContactRequestDTO();
        contactRequestDTO1.setId(1L);
        ContactRequestDTO contactRequestDTO2 = new ContactRequestDTO();
        assertThat(contactRequestDTO1).isNotEqualTo(contactRequestDTO2);
        contactRequestDTO2.setId(contactRequestDTO1.getId());
        assertThat(contactRequestDTO1).isEqualTo(contactRequestDTO2);
        contactRequestDTO2.setId(2L);
        assertThat(contactRequestDTO1).isNotEqualTo(contactRequestDTO2);
        contactRequestDTO1.setId(null);
        assertThat(contactRequestDTO1).isNotEqualTo(contactRequestDTO2);
    }
}
