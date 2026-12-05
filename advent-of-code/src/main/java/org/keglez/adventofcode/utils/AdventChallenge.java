package org.keglez.adventofcode.utils;

import java.io.IOException;
import java.util.List;

public abstract class AdventChallenge {

    protected List<String> data;

    protected AdventChallenge(String path) throws IOException {
        this.data = ResourceLoader.loadCsv(path);
    }

    public abstract void solve();
}
