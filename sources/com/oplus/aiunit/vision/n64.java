package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import java.io.File;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class n64 implements yda, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7450a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n64(int i, Object obj, Object obj2) {
        this.f7450a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        int i = this.f7450a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 2:
                return FileUtils.lambda$listFiles$9((IOFileFilter) obj3, (IOFileFilter) obj2, (File) obj);
            default:
                return ((IOFunction) obj3).lambda$compose$6((IOFunction) obj2, obj);
        }
    }

    @Override // com.oplus.aiunit.vision.yda
    public final void i() {
        kg8.m("CodecHelper", 3, null, new Function0((String) this.b, (BitmapFactory.Options) this.c) { // from class: com.oplus.aiunit.vision.y54

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f12410a;
            public final /* synthetic */ BitmapFactory.Options b;

            {
                this.f12410a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "decodeRegion:err," + que.b.a(this.f12410a) + ",options=" + g42.a(this.b);
            }
        });
    }
}
