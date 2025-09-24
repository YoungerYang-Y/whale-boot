package com.younger.starter.auto.processor;

import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.JavaFile;
import com.squareup.javapoet.ParameterizedTypeName;
import com.squareup.javapoet.TypeSpec;
import com.younger.starter.auto.annotation.AutoCurd;

import javax.annotation.processing.*;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.tools.Diagnostic;
import java.io.IOException;
import java.util.Set;

/**
 * @ClassName: AutoCurdProcessor
 * @Description: 基于注解自动生成Mapper、Service、ServiceImpl
 * @Author: Yang
 * @Date: 2025/9/23 20:32
 * @Version: 1.0
 */
@SupportedAnnotationTypes("com.younger.starter.auto.annotation.AutoCurd")
@SupportedSourceVersion(SourceVersion.RELEASE_21)
public class AutoCurdProcessor extends AbstractProcessor {
    private Filer filer;
    private Messager messager;

    @Override
    public synchronized void init(ProcessingEnvironment processingEnv) {
        super.init(processingEnv);
        this.filer = processingEnv.getFiler();
        this.messager = processingEnv.getMessager();
    }

    @Override
    public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
        if (annotations.isEmpty()) {
            return false;
        }

        for (Element element : roundEnv.getElementsAnnotatedWith(AutoCurd.class)) {
            if (!(element instanceof TypeElement entity)) continue;

            String entityName = entity.getSimpleName().toString();
            String entityPackage = processingEnv.getElementUtils().getPackageOf(entity).getQualifiedName().toString();

            try {
                generateMapper(entityPackage, entityName);
                generateService(entityPackage, entityName);
                generateServiceImpl(entityPackage, entityName);
            } catch (IOException e) {
                messager.printMessage(Diagnostic.Kind.ERROR, "Auto Generate Failed: " + e.getMessage());
            }
        }
        return true;
    }

    private void generateMapper(String entityPkg, String entityName) throws IOException {
        ClassName entityClass = ClassName.get(entityPkg, entityName);
        ClassName baseMapper = ClassName.get("com.baomidou.mybatisplus.core.mapper", "BaseMapper");
        ClassName mapperAnno = ClassName.get("org.apache.ibatis.annotations", "Mapper");

        TypeSpec mapper = TypeSpec.interfaceBuilder(entityName + "Mapper")
                .addModifiers(Modifier.PUBLIC)
                .addAnnotation(mapperAnno)
                .addSuperinterface(ParameterizedTypeName.get(baseMapper, entityClass))
                .build();
        String pkg = entityPkg.replace("entity", "mapper");
        String clsName = entityName + "Mapper";
        JavaFile.builder(pkg, mapper).build().writeTo(filer);
        // 编译日志
        messager.printMessage(Diagnostic.Kind.NOTE, "Auto Generate Class: " + pkg + "." + clsName);
    }

    private void generateService(String entityPkg, String entityName) throws IOException {
        ClassName entityClass = ClassName.get(entityPkg, entityName);
        ClassName iService = ClassName.get("com.baomidou.mybatisplus.extension.service", "IService");

        TypeSpec service = TypeSpec.interfaceBuilder(entityName + "Service")
                .addModifiers(Modifier.PUBLIC)
                .addSuperinterface(ParameterizedTypeName.get(iService, entityClass))
                .build();
        String pkg = entityPkg.replace("entity", "service");
        String clsName = entityName + "Service";
        JavaFile.builder(pkg, service).build().writeTo(filer);
        // 编译日志
        messager.printMessage(Diagnostic.Kind.NOTE, "Auto Generate Class: " + pkg + "." + clsName);
    }

    private void generateServiceImpl(String entityPkg, String entityName) throws IOException {
        ClassName entityClass = ClassName.get(entityPkg, entityName);
        ClassName mapperClass = ClassName.get(entityPkg.replace("entity", "mapper"), entityName + "Mapper");
        ClassName serviceClass = ClassName.get(entityPkg.replace("entity", "service"), entityName + "Service");
        ClassName serviceImpl = ClassName.get("com.baomidou.mybatisplus.extension.service.impl", "ServiceImpl");

        TypeSpec impl = TypeSpec.classBuilder(entityName + "ServiceImpl")
                .addModifiers(Modifier.PUBLIC)
                .addAnnotation(ClassName.get("org.springframework.stereotype", "Service"))
                .superclass(ParameterizedTypeName.get(serviceImpl, mapperClass, entityClass))
                .addSuperinterface(serviceClass)
                .build();

        String pkg = entityPkg.replace("entity", "service.impl");
        String clsName = entityName + "ServiceImpl";
        JavaFile.builder(pkg, impl).build().writeTo(filer);
        // 编译日志
        messager.printMessage(Diagnostic.Kind.NOTE, "Auto Generate Class: " + pkg + "." + clsName);
    }

}
