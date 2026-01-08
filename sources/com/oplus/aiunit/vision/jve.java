package com.oplus.aiunit.vision;

import android.graphics.pdf.PdfDocument;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PdfCreator.kt */
/* loaded from: classes8.dex */
public final class jve {

    /* renamed from: a  reason: collision with root package name */
    public final File f6065a;
    public final List<String> b;
    public boolean c;
    public final PdfDocument d = new PdfDocument();

    public jve(File file, List<String> list) {
        Intrinsics.checkNotNullParameter(file, "pdfFile");
        Intrinsics.checkNotNullParameter(list, "fileList");
        this.f6065a = file;
        this.b = list;
    }
}
