package org.example.fileprocessor.service;

import org.example.fileprocessor.Module;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ModuleService {

    private final List<Module> modules;

    @Autowired
    public ModuleService(List<Module> modules) {
        this.modules = modules;
    }

    public List<Module> findSupportedModules(File file) {
        return modules.stream()
                .filter(module -> module.supports(file))
                .collect(Collectors.toList());
    }
}