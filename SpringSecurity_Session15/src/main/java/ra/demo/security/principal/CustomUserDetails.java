package ra.demo.security.principal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import ra.demo.model.entity.Role;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class CustomUserDetails implements UserDetails {
    private String username;
    private String password;
    private String fullName;
    private Boolean gender;
    private String email;
    private String phone;
    private Boolean enabled;
    private List<? extends GrantedAuthority> authorities;
}

/*
    Trong SpringSecurity có UserDetails chưa thông tin tài khoản đăng nhập:
    - username
    - password
    - enabled


    Để lấy thông tin nhiều hơn về tài khoản sau khi đăng nhập thì tạo ra
    lớp  CustomUserDetails gồm:
    - username
    - password
    - enabled
    - fullName
    - gender
    - email
    - phone
    - List<? extends GrandAuthrities> authorities;
 */
