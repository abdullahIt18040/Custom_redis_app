package com.sil.redisapp.annotations;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.expression.BeanFactoryResolver;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class RedisCacheableProcessor  implements ApplicationContextAware {
    private  static final String KEY_SEPARATOR = ":";
    private final RedisTemplate<Object,Object>redisTemplate;
    private ApplicationContext applicationContext;

    @Around(value = "@annotation(com.sil.redisapp.annotations.RedisCashAble)")
    public Object cacheableProcessor(ProceedingJoinPoint pjp) throws Throwable {
        MethodSignature signature = (MethodSignature)pjp.getSignature();
        String[] paramNames = signature.getParameterNames();
        Object[] args = pjp.getArgs();
        RedisCashAble cashAble = signature.getMethod().getAnnotation(RedisCashAble.class);
        Object cachekey = evaluateExpression(cashAble.Key(),paramNames,args);
        String cashName = cashAble.cacheName();
        String finalKey =cashName+KEY_SEPARATOR+cachekey;
       var valforops  =  redisTemplate.opsForValue();
      Object cacheval =  valforops.get(finalKey);
      if(cacheval != null)
          return cacheval;

      Object targetValue = pjp.proceed();
      long ttl = cashAble.ttl();
      if(ttl>0)
      {
          valforops.set(finalKey,targetValue,ttl,cashAble.timeUnit());
      }else {
          valforops.set(finalKey,targetValue);
      }

        System.out.println(cashAble);
        return  targetValue;
    }

    private Object evaluateExpression(String expression ,String[] paramNames,Object[] args)
    {
        ExpressionParser parser = new SpelExpressionParser();
        StandardEvaluationContext context = new StandardEvaluationContext();
        context.setBeanResolver(new BeanFactoryResolver(this.applicationContext));
        for(int i= 0;i<paramNames.length;i++)
        {
           context.setVariable(paramNames[i],args[i]);
        }
        return parser.parseExpression(expression).getValue(context);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }
}
