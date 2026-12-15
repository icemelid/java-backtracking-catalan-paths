
package com.icemelid.catalanpaths;

import com.icemelid.catalanpaths.generator.CatalanPathGenerator;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        int n = 3;

        CatalanPathGenerator generator =
            new CatalanPathGenerator();

        List<String> paths = generator.generate(n);

        System.out.println("Catalan Paths - n = " + n);
        System.out.println("--------------------------------");

        for (String path : paths) {
            System.out.println(path);
        }

        System.out.println("--------------------------------");
        System.out.println("Total paths: " + paths.size());
    }
}
