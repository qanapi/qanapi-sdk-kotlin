// File generated from our OpenAPI spec by Stainless.

package cloud.qanapi.models.v3.encryption

import cloud.qanapi.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EncryptionSwapingResponseTest {

    @Test
    fun create() {
        val encryptionSwapingResponse =
            EncryptionSwapingResponse.builder()
                .addData("string")
                .addError(
                    EncryptionSwapingResponse.Error.builder().index(0L).message("message").build()
                )
                .build()

        assertThat(encryptionSwapingResponse.data()).containsExactly("string")
        assertThat(encryptionSwapingResponse.errors())
            .containsExactly(
                EncryptionSwapingResponse.Error.builder().index(0L).message("message").build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val encryptionSwapingResponse =
            EncryptionSwapingResponse.builder()
                .addData("string")
                .addError(
                    EncryptionSwapingResponse.Error.builder().index(0L).message("message").build()
                )
                .build()

        val roundtrippedEncryptionSwapingResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(encryptionSwapingResponse),
                jacksonTypeRef<EncryptionSwapingResponse>(),
            )

        assertThat(roundtrippedEncryptionSwapingResponse).isEqualTo(encryptionSwapingResponse)
    }
}
