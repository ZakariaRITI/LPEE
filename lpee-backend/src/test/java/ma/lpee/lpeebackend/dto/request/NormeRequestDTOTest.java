package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NormeRequestDTOTest {
    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "NM ISO 17892-2", "NM EN 12350-2", "NF T 90-015-1", "NF S31-010",
            "ISO/TR 11690-3", "ASTM C114", "ASTM D 4239", "DIN 4150-3",
            "CIE 54.2", "CEI 62053", "USEPA METHOD 7E", "NM EN 12697-31",
            "NM 13.1.078", "NF EN ISO 12224", "iso/tr 11690-3", "ÉN 123",
            "123", "A", "  NM ISO 17892-2  ", "NM  ISO 17892-2"
    })
    void acceptsRealStandardCodes(String code) {
        var request = new NormeRequestDTO();
        request.setCodeNorme(code);
        assertTrue(validator.validateProperty(request, "codeNorme").isEmpty());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {
            " ", "   ", "---", "///", "...", "- / -", "NM_ISO", "ISO:123",
            "ISO@123", "ISO#123", "ISO+123", "ISO(123)", "ISO,123",
            "ISO'123", "ISO’123", "ISO\\123", "ISO\t123", "ISO\n123", "ISO\r123",
            "ISO\u00a0123", "ISO—123", "ISO😀123"
    })
    void rejectsMissingCodesAndDisallowedCharacters(String code) {
        var request = new NormeRequestDTO();
        request.setCodeNorme(code);
        assertFalse(validator.validateProperty(request, "codeNorme").isEmpty());
    }
}
