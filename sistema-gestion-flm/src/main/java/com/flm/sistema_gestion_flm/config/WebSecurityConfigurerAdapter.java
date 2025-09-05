//package com.flm.sistema_gestion_flm.config;
//
//import com.flm.sistema_gestion_flm.service.impl.UserDetailsServiceImpl;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
//import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.builders.WebSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
///**
// * Configuración principal de seguridad para la aplicación FLM
// * Define políticas de autenticación, autorización y gestión de sesiones
// *
// * @extends WebSecurityConfigurerAdapter - Clase base para configurar seguridad web en Spring Security
// */
//@Configuration
//@EnableWebSecurity
//@EnableGlobalMethodSecurity(
//        prePostEnabled = true,    // Habilita @PreAuthorize, @PostAuthorize
//        securedEnabled = true,    // Habilita @Secured
//        jsr250Enabled = true      // Habilita @RolesAllowed
//)
//public class WebSecurityConfigurerAdapter {
//
//    private final UserDetailsServiceImpl userDetailsService;
//    private final AuthEntryPointJwt unauthorizedHandler;
//    private final JwtAuthenticationFilter jwtAuthenticationFilter;
//
//    @Autowired
//    public SecurityConfig(UserDetailsServiceImpl userDetailsService,
//                          AuthEntryPointJwt unauthorizedHandler,
//                          JwtAuthenticationFilter jwtAuthenticationFilter) {
//        this.userDetailsService = userDetailsService;
//        this.unauthorizedHandler = unauthorizedHandler;
//        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
//    }
//
//    /**
//     * Configura el AuthenticationManager para usar nuestro UserDetailsService
//     * y el codificador de contraseñas BCrypt
//     */
//    @Override
//    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
//        auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
//    }
//
//    /**
//     * Expone el AuthenticationManager como un bean para su uso en otros componentes
//     */
//    @Bean
//    @Override
//    public AuthenticationManager authenticationManagerBean() throws Exception {
//        return super.authenticationManagerBean();
//    }
//
//    /**
//     * Configura el codificador de contraseñas BCrypt
//     */
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//
//    /**
//     * Configura las reglas de seguridad HTTP
//     */
//    @Override
//    protected void configure(HttpSecurity http) throws Exception {
//        http
//                // Habilitar CORS y deshabilitar CSRF
//                .cors().and().csrf().disable()
//
//                // Configurar manejo de excepciones
//                .exceptionHandling().authenticationEntryPoint(unauthorizedHandler).and()
//
//                // Configurar política de sesiones como sin estado (stateless)
//                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).and()
//
//                // Configurar autorización de solicitudes
//                .authorizeRequests()
//                // Endpoints públicos
//                .antMatchers("/api/v1/auth/**").permitAll()
//                .antMatchers("/api/v1/public/**").permitAll()
//
//                // Documentación y consola H2 (solo en desarrollo)
//                .antMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-resources/**").permitAll()
//                .antMatchers("/h2-console/**").permitAll()
//
//                // Endpoints administrativos
//                .antMatchers("/api/v1/admin/**").hasRole("ADMINISTRADOR")
//
//                // Endpoints para coordinadores
//                .antMatchers("/api/v1/coordinador/**").hasAnyRole("COORDINADOR", "ADMINISTRADOR")
//
//                // Todas las demás solicitudes requieren autenticación
//                .anyRequest().authenticated().and()
//
//                // Agregar filtro JWT antes del filtro de autenticación de nombre de usuario y contraseña
//                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
//
//        // Para entorno de desarrollo con H2 console (deshabilitar protección de frame options)
//        http.headers().frameOptions().disable();
//    }
//
//    /**
//     * Configuración para ignorar ciertos recursos en la seguridad de Spring
//     */
//    @Override
//    public void configure(WebSecurity web) throws Exception {
//        web.ignoring().antMatchers(
//                "/v3/api-docs/**",
//                "/swagger-ui.html",
//                "/swagger-ui/**",
//                "/webjars/**",
//                "/h2-console/**",
//                "/resources/**",
//                "/static/**",
//                "/css/**",
//                "/js/**",
//                "/images/**"
//        );
//    }
//}