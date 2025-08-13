package dev.canercin.reflection_demo.service;

import dev.canercin.reflection_demo.annotations.SampleAnnotation;
import org.springframework.stereotype.Service;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;

/**
 * Service for demonstrating Java Reflection API operations on class methods.
 */
@Service
public class MethodLevelReflection {

    /**
     * Returns the names of all declared methods in the given class.
     *
     * @param clazz the class to inspect
     * @return a list of names of all declared methods in the class
     */
    public <T> List<String> getDeclaredMethods(Class<T> clazz) {
        return Arrays.stream(clazz.getDeclaredMethods())
                .map(Method::getName)
                .toList();
    }

    /**
     * Returns the names of all public methods in the given class.
     *
     * @param clazz the class to inspect
     * @return a list of names of all public methods in the class
     */
    public <T> List<String> getPublicMethods(Class<T> clazz) {
        return Arrays.stream(clazz.getMethods())
                .map(Method::getName)
                .toList();
    }

    /**
     * Returns the names of all protected methods in the given class.
     *
     * @param clazz the class to inspect
     * @return a list of names of all protected methods in the class
     */
    public <T> List<String> getProtectedMethods(Class<T> clazz) {
        return Arrays.stream(clazz.getDeclaredMethods())
                .filter(method -> Modifier.isProtected(method.getModifiers()))
                .map(Method::getName)
                .toList();
    }

    /**
     * Returns the names of all private methods in the given class.
     *
     * @param clazz the class to inspect
     * @return a list of names of all private methods in the class
     */
    public <T> List<String> getPrivateMethods(Class<T> clazz) {
        return Arrays.stream(clazz.getDeclaredMethods())
                .filter(method -> Modifier.isPrivate(method.getModifiers()))
                .map(Method::getName)
                .toList();
    }

    /**
     * Returns the names of all methods in the given class that are annotated with SampleAnnotation.
     *
     * @param clazz the class to inspect
     * @return a list of names of all annotated methods in the class
     */
    public <T> List<String> getAnnotationPresentMethod(Class<T> clazz) {
        return Arrays.stream(clazz.getDeclaredMethods())
                .filter(method -> method.isAnnotationPresent(SampleAnnotation.class))
                .map(Method::getName)
                .toList();
    }

    /**
     * Invokes the static method named "staticMethod" with a String parameter "Hello Reflection!".
     *
     * @param clazz the class to inspect
     */
    public <T> String runMethod(Class<T> clazz) {
        Method willWorkMethod = Arrays.stream(clazz.getDeclaredMethods())
                .filter(method -> "staticMethod".equals(method.getName()))
                .toList().getFirst();

        try {
            return willWorkMethod.invoke(null, "Hello Reflection!").toString();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
}
