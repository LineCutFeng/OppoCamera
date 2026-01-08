package co.polarr.processing.entities;

import java.io.File;
import java.util.Map;

/* loaded from: classes.dex */
public class ResultItem {
    public Map<String, Object> features;
    public String filePath;

    public String toString() {
        return new File(this.filePath).getName();
    }
}
