package dev.canercin.reflection_demo.dto;


import dev.canercin.reflection_demo.annotations.SampleAnnotation;

@SampleAnnotation
public class ReflectionDemoClass {
    // Alanlar
    private String privateField = "privateField";
    protected int protectedField = 42;
    @SampleAnnotation
    public boolean publicField = true;

    // Varsayılan constructor
    public ReflectionDemoClass() {
        // ...existing code...
    }

    // Parametreli constructor
    public ReflectionDemoClass(String privateField, int protectedField, boolean publicField) {
        this.privateField = privateField;
        this.protectedField = protectedField;
        this.publicField = publicField;
    }

    // Sadece privateField için constructor
    protected ReflectionDemoClass(String privateField) {
        this.privateField = privateField;
    }

    // Private constructor
    private ReflectionDemoClass(int protectedField) {
        this.protectedField = protectedField;
    }

    // Getter ve Setter'lar
    public String getPrivateField() {
        return privateField;
    }

    public void setPrivateField(String privateField) {
        this.privateField = privateField;
    }

    public int getProtectedField() {
        return protectedField;
    }

    public void setProtectedField(int protectedField) {
        this.protectedField = protectedField;
    }

    public boolean isPublicField() {
        return publicField;
    }

    public void setPublicField(boolean publicField) {
        this.publicField = publicField;
    }

    // Public metot
    @SampleAnnotation
    public String publicMethod(String param) {
        return "publicMethod: " + param;
    }

    // Protected metot
    protected int protectedMethod(int x, int y) {
        return x + y;
    }

    // Private metot
    private String privateMethod() {
        return "privateMethod çalıştı!";
    }

    // Reflection ile çağrılabilecek örnek bir metot
    public static String staticMethod(String msg) {
        return "staticMethod: " + msg;
    }
}
