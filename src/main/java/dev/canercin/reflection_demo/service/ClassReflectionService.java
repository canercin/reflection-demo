package dev.canercin.reflection_demo.service;

import dev.canercin.reflection_demo.annotations.SampleAnnotation;
import org.springframework.stereotype.Service;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;

/**
 * Service for demonstrating Java Reflection API operations on class-level information.
 */
@Service
public class ClassReflectionService {

    /**
     * Returns the simple name of the given class.
     *
     * @param clazz the class to inspect
     * @return the simple name of the class
     */
    public <T> String getClassName(Class<T> clazz) {
        return clazz.getSimpleName();
    }

    /**
     * Returns the package name of the given class.
     *
     * @param clazz the class to inspect
     * @return the package name of the class
     */
    public <T> String getPackageName(Class<T> clazz) {
        return clazz.getPackageName();
    }

    /**
     * Returns the name of the superclass of the given class.
     *
     * @param clazz the class to inspect
     * @return the name of the superclass, or null if none
     */
    public <T> String getSuperClassName(Class<T> clazz) {
        Class<?> superClass = clazz.getSuperclass();
        return superClass != null ? superClass.getName() : null;
    }

    /**
     * Returns the names of all interfaces implemented by the given class.
     *
     * @param clazz the class to inspect
     * @return a list of interface names
     */
    public <T> List<String> getInterfaces(Class<T> clazz) {
        return Arrays.stream(clazz.getInterfaces())
                .map(Class::getName)
                .toList();
    }

    /**
     * Returns the string representation of the class modifiers (public, abstract, final, etc.).
     *
     * @param clazz the class to inspect
     * @return the string representation of the class modifiers
     */
    public <T> String getModifiers(Class<T> clazz) {
        return Modifier.toString(clazz.getModifiers());
    }

    /**
     * Returns the names of all annotations present on the class.
     *
     * @param clazz the class to inspect
     * @return a list of annotation class names
     */
    public <T> List<String> getAnnotations(Class<T> clazz) {
        return Arrays.stream(clazz.getAnnotations())
                .map(Annotation::annotationType)
                .map(Class::getName)
                .toList();
    }

    /**
     * Returns the names of all declared constructors of the class.
     *
     * @param clazz the class to inspect
     * @return a list of constructor signatures as strings
     */
    public <T> List<String> getConstructors(Class<T> clazz) {
        return Arrays.stream(clazz.getDeclaredConstructors())
                .map(Constructor::toString)
                .toList();
    }

    public <T> Boolean isAnnotatedWith(Class<T> clazz) {
        return clazz.isAnnotationPresent(SampleAnnotation.class);
    }
}
