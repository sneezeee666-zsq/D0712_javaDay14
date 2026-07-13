package com.nuist.test2;

public class Student {
    public String name;
    private Integer age;
    public Student(String name, Integer age) {
        this.name = name;
        this.age = age;
        System.out.println("有参构造方法");
    }
    public Student() {
        System.out.println("无参构造方法");
    }

    public void setAge(Integer age) {
        this.age = age;
    }
    public Integer getAge() {
        return age;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
