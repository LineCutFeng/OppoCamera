package com.oplus.aiunit.vision;

import com.oplus.gallery.questionnaire.data.remote.QuestionnaireService;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import okhttp3.logging.HttpLoggingInterceptor;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class gci implements HttpLoggingInterceptor.Logger, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4531a;

    public /* synthetic */ gci(int i) {
        this.f4531a = i;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        switch (this.f4531a) {
            case 1:
                return Long.valueOf(FileUtils.lastModified((File) obj));
            default:
                return Boolean.valueOf(Files.deleteIfExists((Path) obj));
        }
    }

    @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
    public final void log(String str) {
        QuestionnaireService.Companion.a(str);
    }
}
