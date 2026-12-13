package cn.luern0313.wristbilibili.util.json;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import cn.luern0313.lson.annotation.LsonDefinedAnnotation;
import cn.luern0313.wristbilibili.util.DataProcessUtil;
import cn.luern0313.wristbilibili.util.LruCacheUtil;

/** DateFormat（原仓库未提交，按源码用法重建）。 */
@LsonDefinedAnnotation(config = DateFormat.DateFormatConfig.class, acceptableDeserializationType = LsonDefinedAnnotation.AcceptableType.NUMBER, acceptableSerializationType = LsonDefinedAnnotation.AcceptableType.STRING)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface DateFormat
{
    class DateFormatConfig implements LsonDefinedAnnotation.LsonDefinedAnnotationConfig
    {
        @Override public Object deserialization(Object value, Annotation annotation, Object object)
        {
            try { return DataProcessUtil.getTime(Integer.parseInt(value.toString()), "yyyy-MM-dd"); }
            catch (Exception e) { return value.toString(); }
        }
        @Override public Object serialization(Object value, Annotation annotation, Object object) { return value; }
    }
}
