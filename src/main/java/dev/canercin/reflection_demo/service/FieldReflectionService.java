package dev.canercin.reflection_demo.service;

import dev.canercin.reflection_demo.annotations.SampleAnnotation;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;

/**
 * Service for demonstrating Java Reflection API operations on classes and their fields.
 */
@Service
public class FieldReflectionService {

    /**
     * Returns the names of all declared fields in the given class.
     *
     * @param clazz the class to inspect
     * @return a list of names of all declared fields in the class
     */
    public <T> List<String> getDeclaredFields(Class<T> clazz) {
        return Arrays.stream(clazz.getDeclaredFields())
                .map(Field::getName)
                .toList();
    }

    /**
     * Returns the names of all public fields in the given class.
     *
     * @param clazz the class to inspect
     * @return a list of names of all public fields in the class
     */
    public <T> List<String> getPublicFields(Class<T> clazz) {
        return Arrays.stream(clazz.getFields())
                .map(Field::getName)
                .toList();
    }

    /**
     * Returns the names of all protected fields in the given class.
     *
     * @param clazz the class to inspect
     * @return a list of names of all protected fields in the class
     */
    public <T> List<String> getProtectedFields(Class<T> clazz) {
        return Arrays.stream(clazz.getDeclaredFields())
                .filter(field -> Modifier.isProtected(field.getModifiers()))
                .map(Field::getName)
                .toList();
    }

    /**
     * Returns the names of all private fields in the given class.
     *
     * @param clazz the class to inspect
     * @return a list of names of all private fields in the class
     */
    public <T> List<String> getPrivateFields(Class<T> clazz) {
        return Arrays.stream(clazz.getDeclaredFields())
                .filter(field -> Modifier.isPrivate(field.getModifiers()))
                .map(Field::getName)
                .toList();
    }

    /**
     * Returns the names of all static fields in the given class.
     *
     * @param clazz the class to inspect
     * @return a list of names of all static fields in the class
     */
    public <T> List<String> getStaticFields(Class<T> clazz) {
        return Arrays.stream(clazz.getDeclaredFields())
                .filter(field -> Modifier.isStatic(field.getModifiers()))
                .map(Field::getName)
                .toList();
    }

    /**
     * Returns the names of all final fields in the given class.
     *
     * @param clazz the class to inspect
     * @return a list of names of all final fields in the class
     */
    public <T> List<String> getFinalFields(Class<T> clazz) {
        return Arrays.stream(clazz.getDeclaredFields())
                .filter(field -> Modifier.isFinal(field.getModifiers()))
                .map(Field::getName)
                .toList();
    }

    /**
     * Returns the names of all fields in the given class that are annotated with the specified annotation.
     *
     * @param clazz the class to inspect
     * @return a list of names of all annotated fields in the class
     */
    public <T> List<String> getAnnotadedFields(Class<T> clazz) {
        return Arrays.stream(clazz.getDeclaredFields())
                .filter(field -> field.isAnnotationPresent(SampleAnnotation.class))
                .map(Field::getName)
                .toList();
    }
}
