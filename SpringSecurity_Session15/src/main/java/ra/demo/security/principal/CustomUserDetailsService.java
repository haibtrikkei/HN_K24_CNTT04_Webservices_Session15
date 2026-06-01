package ra.demo.security.principal;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ra.demo.exception.EmployeeNotFoundException;
import ra.demo.model.entity.Users;
import ra.demo.repository.UserRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users = userRepository.findUsersByUsername(username).orElseThrow(() -> new NoSuchElementException("Không tồn tại user: " + username));
        return CustomUserDetails.builder()
                .build();

    }
}

/*
 Trong SpringSecurity chỉ lớp lớp UserDetailsService xử lý với
 UserDetails

 Đã thay lớp CustomUserDetails thì cũng cần cài đặt lại lớp UserDetailsService
 để xử lý với nhiều thuộc tính hơn
 */