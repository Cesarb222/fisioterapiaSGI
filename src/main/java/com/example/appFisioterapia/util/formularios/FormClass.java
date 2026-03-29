package com.example.appFisioterapia.util.formularios;

import java.util.*;

public class FormClass {
    public static final Map<String,String> methods = new HashMap<>(){{
        put("ADD","POST");
        put("UPDATE","PUT");
        put("DELETE","DELETE");
        put("UPDATEPATCH","PATCH");
        put("OPTIONS","OPTION");
    }};
    public static final Map<String,String> types = new HashMap<>(){{
       put("NUMBER","number");
       put("STRING","text");
       put("DATE","date");
       put("DATETIME","datetime");
       put("EMAIL","email");
       put("PASSWORD","password");
       put("PHONE","tel");
       put("CHECKBOX","checkbox");
    }};
    private String name;
    private String placeholder;
    private Object value;

    private Boolean input;
    private Boolean select;
    private String method;
    private String type;

    private String action;
    private String clase;

    private List<String> options;

    public FormClass(String name ,String placeholder, Object value , Boolean input,  String method, String type,String action,String clase) {
        this.name = name;
        this.placeholder = placeholder;
        this.value = value;
        this.input = input;
        this.method = method;
        this.type = type;
        this.action = action;
        this.clase = clase;
    }

    public FormClass(String name, String placeholder, Object value, Boolean select, String method, String type, List<String> options,String action,String clase) {
        this.name = name;
        this.placeholder = placeholder;
        this.value = value;
        this.select = select;
        this.method = method;
        this.type = type;
        this.options = options;
        this.action = action;
        this.clase = clase;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public Map<String, String> getMethods() {
        return methods;
    }

    public Map<String, String> getTypes() {
        return types;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPlaceholder() {
        return placeholder;
    }

    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    public Boolean getInput() {
        return input;
    }

    public void setInput(Boolean input) {
        this.input = input;
    }

    public Boolean getSelect() {
        return select;
    }

    public void setSelect(Boolean select) {
        this.select = select;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<String> getOptions() {
        return options;
    }

    public void setOptions(List<String> options) {
        this.options = options;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }
}
