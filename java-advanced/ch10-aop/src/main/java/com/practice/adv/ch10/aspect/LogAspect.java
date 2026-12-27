package com.practice.adv.ch10.aspect;

import com.practice.adv.ch10.trace.TraceRecorder;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * 切点统一为：execution(public * com.practice.adv.ch10.service.*.*(..))
 */
@Aspect
@Component
@Order(2)
public class LogAspect {

    private final TraceRecorder recorder;

    public LogAspect(TraceRecorder recorder) {
        this.recorder = recorder;
    }

    // TODO E10-1: 加 @Before 注解并指定上面的切点；
    //             方法体内调用 recorder.add("before")（也可以打印 point.getTarget()、point.getArgs()）
    public void before(JoinPoint point) {
    }

    // TODO E10-2: 加 @After 注解并指定上面的切点；方法体内调用 recorder.add("after")
    public void after(JoinPoint point) {
    }

    // TODO E10-3: 加 @Around 注解并指定上面的切点；
    //             point.proceed() 之前 recorder.add("around-before")，
    //             拿到返回值后 recorder.add("around-after")，最后返回该返回值
    public Object around(ProceedingJoinPoint point) throws Throwable {
        return null;
    }

    // TODO E10-4: 加 @AfterThrowing，value 为上面的切点、throwing = "ex"；
    //             方法体内 recorder.add("throwing:" + ex.getMessage())
    public void afterThrowing(JoinPoint point, Exception ex) {
    }
}
