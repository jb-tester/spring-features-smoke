package com.mytests.spring.springBootSmokeTest.configprops;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;


@ConfigurationProperties("my.conf.props")
public class MyConfigProperties {
    private boolean flag = false;
    String prop0 = "prop0_default";
    String prop1;
    Map<String,InnerPojo> pojoMap;

    // check gutter navigation:
    // unordered, unclear items
    public MyConfigProperties(boolean flag, String prop0, String prop1, Map<String, InnerPojo> pojoMap) {
        this.prop0 = prop0;
        this.pojoMap = pojoMap;
        this.flag = flag;
        prop1 = prop1;
    }

    public String getProp0() {
        return prop0;
    }

    public String getProp1() {
        return prop1;
    }

    public Map<String, InnerPojo> getPojoMap() {
        return pojoMap;
    }

    public boolean isFlag() {
        return flag;
    }

    public static class InnerPojo {
        String str;
        List<String> strList;

        public String getStr() {
            return str;
        }

        public void setStr(String str) {
            this.str = str;
        }

        public List<String> getStrList() {
            return strList;
        }

        public void setStrList(List<String> strList) {
            this.strList = strList;
        }
    }
}
