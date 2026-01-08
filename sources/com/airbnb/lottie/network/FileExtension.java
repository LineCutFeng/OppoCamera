package com.airbnb.lottie.network;

import com.oplus.aiunit.vision.p0c;

/* loaded from: classes.dex */
public enum FileExtension {
    JSON(".json"),
    ZIP(".zip");
    
    public final String extension;

    FileExtension(String str) {
        this.extension = str;
    }

    public static FileExtension forFile(String str) {
        FileExtension[] values = values();
        for (FileExtension fileExtension : values) {
            if (str.endsWith(fileExtension.extension)) {
                return fileExtension;
            }
        }
        p0c.b("Unable to find correct extension for " + str);
        return JSON;
    }

    public String tempExtension() {
        return ".temp" + this.extension;
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        return this.extension;
    }
}
