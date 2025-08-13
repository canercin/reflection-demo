package dev.canercin.reflection_demo.rest;

import dev.canercin.reflection_demo.dto.ReflectionDemoClass;
import dev.canercin.reflection_demo.service.FieldReflectionService;
import dev.canercin.reflection_demo.service.MethodLevelReflection;
import dev.canercin.reflection_demo.service.ClassReflectionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reflection")
public class ReflectionController {

    private final FieldReflectionService fieldReflectionService;
    private final MethodLevelReflection methodLevelReflection;
    private final ClassReflectionService classReflectionService;

    public ReflectionController(FieldReflectionService fieldReflectionService,
                               MethodLevelReflection methodLevelReflection,
                               ClassReflectionService classReflectionService) {
        this.fieldReflectionService = fieldReflectionService;
        this.methodLevelReflection = methodLevelReflection;
        this.classReflectionService = classReflectionService;
    }

    /* Field Level Reflection -- START */

    @GetMapping("/declared-fields")
    public List<String> getDeclaredFields() {
        return fieldReflectionService.getDeclaredFields(ReflectionDemoClass.class);
    }

    @GetMapping("/private-fields")
    public List<String> getPrivateFields() {
        return fieldReflectionService.getPrivateFields(ReflectionDemoClass.class);
    }

    @GetMapping("/public-fields")
    public List<String> getPublicFields() {
        return fieldReflectionService.getPublicFields(ReflectionDemoClass.class);
    }

    @GetMapping("/protected-fields")
    public List<String> getProtectedFields() {
        return fieldReflectionService.getProtectedFields(ReflectionDemoClass.class);
    }

    @GetMapping("/static-fields")
    public List<String> getStaticFields() {
        return fieldReflectionService.getStaticFields(ReflectionDemoClass.class);
    }

    @GetMapping("/final-fields")
    public List<String> getFinalFields() {
        return fieldReflectionService.getFinalFields(ReflectionDemoClass.class);
    }

    @GetMapping("/annotated-fields")
    public List<String> getAnnotatedFields() {
        return fieldReflectionService.getAnnotadedFields(ReflectionDemoClass.class);
    }

    /* Field Level Reflection -- END */

    /* Method Level Reflection -- START */

    @GetMapping("/declared-methods")
    public List<String> getDeclaredMethods() {
        return methodLevelReflection.getDeclaredMethods(ReflectionDemoClass.class);
    }

    @GetMapping("/public-methods")
    public List<String> getPublicMethods() {
        return methodLevelReflection.getPublicMethods(ReflectionDemoClass.class);
    }

    @GetMapping("/protected-methods")
    public List<String> getProtectedMethods() {
        return methodLevelReflection.getProtectedMethods(ReflectionDemoClass.class);
    }

    @GetMapping("/private-methods")
    public List<String> getPrivateMethods() {
        return methodLevelReflection.getPrivateMethods(ReflectionDemoClass.class);
    }

    @GetMapping("/annotated-methods")
    public List<String> getAnnotatedMethods() {
        return methodLevelReflection.getAnnotationPresentMethod(ReflectionDemoClass.class);
    }

    @GetMapping("/run-method")
    public String runMethod() {
        return methodLevelReflection.runMethod(ReflectionDemoClass.class);
    }

    /* Method Level Reflection -- END */

    /* Class Level Reflection -- START */

    @GetMapping("/class-name")
    public String getClassName() {
        return classReflectionService.getClassName(ReflectionDemoClass.class);
    }

    @GetMapping("/package-name")
    public String getPackageName() {
        return classReflectionService.getPackageName(ReflectionDemoClass.class);
    }

    @GetMapping("/super-class-name")
    public String getSuperClassName() {
        return classReflectionService.getSuperClassName(ReflectionDemoClass.class);
    }

    @GetMapping("/interfaces")
    public List<String> getInterfaces() {
        return classReflectionService.getInterfaces(ReflectionDemoClass.class);
    }

    @GetMapping("/modifiers")
    public String getModifiers() {
        return classReflectionService.getModifiers(ReflectionDemoClass.class);
    }

    @GetMapping("/annotations")
    public List<String> getAnnotations() {
        return classReflectionService.getAnnotations(ReflectionDemoClass.class);
    }

    @GetMapping("/constructors")
    public List<String> getConstructors() {
        return classReflectionService.getConstructors(ReflectionDemoClass.class);
    }

    @GetMapping("/is-annotated-with")
    public Boolean isAnnotatedWith() {
        return classReflectionService.isAnnotatedWith(ReflectionDemoClass.class);
    }

    /* Class Level Reflection -- END */
}
