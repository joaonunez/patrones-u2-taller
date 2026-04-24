package cl.patrones.taller.u2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import cl.patrones.taller.u2.tienda.adapter.UsuarioAnonimo;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
		httpSecurity
			.authorizeHttpRequests(authz -> authz
				// h2 usa esta ruta para su consola, por eso se deja libre
				.requestMatchers(new AntPathRequestMatcher("/h2-console/**")).permitAll()
				.anyRequest().permitAll()
			)
			.formLogin(form -> form.loginPage("/ingresar").loginProcessingUrl("/ingresar").permitAll())
			.logout(logout -> logout.logoutRequestMatcher(new AntPathRequestMatcher("/logout", "GET")).permitAll())
			// h2 envia formularios propios, por eso aqui se ignora csrf
			.csrf(csrf -> csrf.ignoringRequestMatchers(new AntPathRequestMatcher("/h2-console/**")))
			// h2 se abre dentro de frames, por eso se permite same origin
			.headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
			// deja un principal compatible con la vista cuando nadie ha iniciado sesion
			.anonymous(anonymous -> anonymous.principal(new UsuarioAnonimo()))
		;
		return httpSecurity.build();
	}

    @Bean
    PasswordEncoder passwordEncoder() {
    	return new BCryptPasswordEncoder();
    }
}
