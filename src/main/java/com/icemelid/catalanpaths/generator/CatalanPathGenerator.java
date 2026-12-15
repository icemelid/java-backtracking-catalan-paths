
package com.icemelid.catalanpaths.generator;

import java.util.ArrayList;
import java.util.List;

public class CatalanPathGenerator {

    public List<String> generate(int n) {

        if (n < 0) {
            throw new IllegalArgumentException(
                "Grid size cannot be negative"
            );
        }

        List<String> results = new ArrayList<>();

        backtrack(
            0,
            0,
            n,
            new StringBuilder(),
            results
        );

        return results;
    }

    private void backtrack(
            int right,
            int down,
            int n,
            StringBuilder path,
            List<String> results) {

        // Destination reached: store the complete path
        if (right == n && down == n) {
            results.add(path.toString());
            return;
        }

        // Explore moving Right
        if (right < n) {

            path.append('R');

            backtrack(
                right + 1,
                down,
                n,
                path,
                results
            );

            // Backtrack: undo the last move
            path.deleteCharAt(path.length() - 1);
        }

        // Explore moving Down without crossing the diagonal
        if (down < n && down < right) {

            path.append('D');

            backtrack(
                right,
                down + 1,
                n,
                path,
                results
            );

            // Backtrack: undo the last move
            path.deleteCharAt(path.length() - 1);
        }
    }
}
