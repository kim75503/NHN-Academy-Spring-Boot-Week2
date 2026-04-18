package com.nhnacademy.springweekfinal.user.service;

import com.nhnacademy.springweekfinal.user.domain.Customer;
import com.nhnacademy.springweekfinal.user.domain.CSStaff;
import com.nhnacademy.springweekfinal.user.domain.User;
import com.nhnacademy.springweekfinal.user.exception.InvalidPasswordException;
import com.nhnacademy.springweekfinal.user.exception.UserNotFoundException;
import com.nhnacademy.springweekfinal.user.repository.UserRepository;
import com.nhnacademy.springweekfinal.user.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    private Customer customer;
    private CSStaff csStaff;

    @BeforeEach
    void setUp() {
        customer = new Customer("user01", "홍길동", "pass1234");
        csStaff = new CSStaff("admin01", "이관리", "admin1234");
    }

    @Test
    @DisplayName("고객 로그인 성공")
    void loginCustomer_success() {
        given(userRepository.findByLoginId("user01")).willReturn(Optional.of(customer));

        User result = userService.login("user01", "pass1234");

        assertThat(result).isInstanceOf(Customer.class);
        assertThat(result.getLoginId()).isEqualTo("user01");
        assertThat(result.getRole()).isEqualTo("ROLE_USER");
    }

    @Test
    @DisplayName("CS담당자 로그인 성공")
    void loginCSStaff_success() {
        given(userRepository.findByLoginId("admin01")).willReturn(Optional.of(csStaff));

        User result = userService.login("admin01", "admin1234");

        assertThat(result).isInstanceOf(CSStaff.class);
        assertThat(result.getRole()).isEqualTo("ROLE_ADMIN");
    }

    @Test
    @DisplayName("존재하지 않는 아이디로 로그인 시 UserNotFoundException 발생")
    void login_userNotFound() {
        given(userRepository.findByLoginId("unknown")).willReturn(Optional.empty());

        assertThatThrownBy(() -> userService.login("unknown", "pass1234"))
                .isInstanceOf(UserNotFoundException.class);
    }

    @Test
    @DisplayName("비밀번호 불일치 시 InvalidPasswordException 발생")
    void login_invalidPassword() {
        given(userRepository.findByLoginId("user01")).willReturn(Optional.of(customer));

        assertThatThrownBy(() -> userService.login("user01", "wrongPassword"))
                .isInstanceOf(InvalidPasswordException.class);
    }
}
