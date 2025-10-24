package HospitalManagement.entity;

import HospitalManagement.entity.type.AuthProviderType;
import HospitalManagement.entity.type.RoleType;
import HospitalManagement.security.RolePermissionMapping;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(unique = true, nullable = false)
    private String username;
    private String password;

    private String providerId;

    @Enumerated(EnumType.STRING)
    private AuthProviderType providerType;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    Set<RoleType> roles = new HashSet<>();

    @Override
    public Collection<SimpleGrantedAuthority> getAuthorities() {

        Set<SimpleGrantedAuthority> authorities = new HashSet<>();

        for(RoleType type: roles) {
            Set<SimpleGrantedAuthority> permission = RolePermissionMapping.getAuthoritiesForRole(type);
            authorities.addAll(permission);
            authorities.add(new SimpleGrantedAuthority("ROLE_"+type.name()));
        }
        return authorities;

    }
}



















