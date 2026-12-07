// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.xuanji.qqbot.spring;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** SUBSCRIBE_MESSAGE_STATUS：订阅消息授权状态变更。 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SubscribeMessageStatusEvent {
}
