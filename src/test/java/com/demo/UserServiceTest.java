package com.demo;

import com.demo.bean.User;
import com.demo.conf.AppConfig;
import com.demo.conf.DataSourceConfig;
import com.demo.conf.DaoConfig;
import com.demo.service.UserService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes={AppConfig.class, DataSourceConfig.class, DaoConfig.class})
public class UserServiceTest {
    @Autowired
    private UserService userService;

    @Test
    public void save(){
        User o = new User();
        o.setFullName("admin");
        o.setPasswd("admin123");
        userService.save(o);
    }
}

