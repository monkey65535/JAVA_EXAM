package com.practice.common;

import com.practice.ch02.J02DataTypes;
import com.practice.ch03.J03PackageImport;
import com.practice.ch04.J04ClassObject;
import com.practice.ch05.J05DeepClass;
import com.practice.ch06.J06Inheritance;
import com.practice.ch07.J07Abstract;
import com.practice.ch07.J07Annotation;
import com.practice.ch07.J07Overload;
import com.practice.ch08.J08EnumInterface;
import com.practice.ch09.J09DataStructures;
import com.practice.ch10.J10Collection;
import com.practice.ch10.J10Generic;
import com.practice.ch10.J10Map;
import com.practice.ch11.J11Date;
import com.practice.ch11.J11String;
import com.practice.ch12.J12Exception;
import com.practice.ch13.J13Thread;
import com.practice.ch14.J14Concurrency;
import com.practice.ch15.J15IO;
import com.practice.ch15.J15Reflection;

/**
 * 一键运行全部练习的自测（Java-2 ~ Java-15；Java-1 是 labs/ch01-jdk-jre 里的命令行实验）。
 * 也可以单独运行某一个 J 类的 main。
 */
public class AllTests {

    public static void main(String[] args) throws Exception {
        J02DataTypes.main(new String[0]);
        J03PackageImport.main(new String[0]);
        J04ClassObject.main(new String[0]);
        J05DeepClass.main(new String[0]);
        J06Inheritance.main(new String[0]);
        J07Abstract.main(new String[0]);
        J07Overload.main(new String[0]);
        J07Annotation.main(new String[0]);
        J08EnumInterface.main(new String[0]);
        J09DataStructures.main(new String[0]);
        J10Collection.main(new String[0]);
        J10Map.main(new String[0]);
        J10Generic.main(new String[0]);
        J11String.main(new String[0]);
        J11Date.main(new String[0]);
        J12Exception.main(new String[0]);
        J13Thread.main(new String[0]);
        J14Concurrency.main(new String[0]);
        J15IO.main(new String[0]);
        J15Reflection.main(new String[0]);
        Check.printTotal();
    }
}
