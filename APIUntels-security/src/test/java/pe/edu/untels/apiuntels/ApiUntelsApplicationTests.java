package pe.edu.untels.apiuntels;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import pe.edu.untels.apiuntels.securities.JwtTokenUtil;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ApiUntelsApplicationTests {

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Test
    void contextLoads() {
    }

    @Test
    void testJwtTokenGenerationAndValidation() {
        UserDetails userDetails = new User("testuser", "password", Collections.emptyList());
        String token = jwtTokenUtil.generateToken(userDetails);
        assertNotNull(token);
        
        String username = jwtTokenUtil.getUsernameFromToken(token);
        assertEquals("testuser", username);
        
        assertTrue(jwtTokenUtil.validateToken(token, userDetails));
    }
}
