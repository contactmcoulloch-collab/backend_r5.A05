package R5A05.API.Auth;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class R505UserDetailsService implements UserDetailsService {

    private final String encodedPassword;

    public R505UserDetailsService(PasswordEncoder passwordEncoder) {
        this.encodedPassword = passwordEncoder.encode("mdp");
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        if ("entraineur".equals(username)) {
            return User.withUsername("entraineur")
                    .password(encodedPassword)
                    .roles("ENTRAINEUR")
                    .build();
        }

        if ("joueur".equals(username)) {
            return User.withUsername("joueur")
                    .password(encodedPassword)
                    .roles("JOUEUR")
                    .build();
        }

        throw new UsernameNotFoundException(username);
    }
}