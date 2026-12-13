package cn.luern0313.wristbilibili.util.json;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import cn.luern0313.lson.annotation.LsonDefinedAnnotation;
import cn.luern0313.wristbilibili.util.DataProcessUtil;
import cn.luern0313.wristbilibili.util.LruCacheUtil;

/** ImageUrlHandle（原仓库未提交，按源码用法重建）。 */
@LsonDefinedAnnotation(config = ImageUrlHandle.ImageUrlHandleConfig.class, acceptableDeserializationType = LsonDefinedAnnotation.AcceptableType.STRING, acceptableSerializationType = LsonDefinedAnnotation.AcceptableType.STRING)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ImageUrlHandle
{
    class ImageUrlHandleConfig implements LsonDefinedAnnotation.LsonDefinedAnnotationConfig
    {
        @Override public Object deserialization(Object value, Annotation annotation, Object object)
        {
            try { return LruCacheUtil.getImageUrl(value.toString()); }
            catch (Exception e) { return value.toString(); }
        }
        @Override public Object serialization(Object value, Annotation annotation, Object object) { return value; }
    }
}
