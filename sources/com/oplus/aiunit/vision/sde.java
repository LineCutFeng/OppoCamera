package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.operating.stack.CommandFormat;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OperatingExporter.kt */
@SourceDebugExtension({"SMAP\nOperatingExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperatingExporter.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/OperatingExporter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1747#2,3:116\n1747#2,3:119\n1549#2:123\n1620#2,3:124\n1#3:122\n*S KotlinDebug\n*F\n+ 1 OperatingExporter.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/OperatingExporter\n*L\n40#1:116,3\n41#1:119,3\n81#1:123\n81#1:124,3\n*E\n"})
/* loaded from: classes10.dex */
public final class sde {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy<List<String>> f9857a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: OperatingExporter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<List<? extends String>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            AvEffect.j0.f14111a.getClass();
            String str = AvEffect.j0.b;
            AvEffect.c.f14096a.getClass();
            String str2 = AvEffect.c.b;
            AvEffect.t.f14121a.getClass();
            String str3 = AvEffect.t.b;
            AvEffect.c0.f14097a.getClass();
            String str4 = AvEffect.c0.b;
            AvEffect.a0.f14093a.getClass();
            return CollectionsKt.listOf((Object[]) new String[]{str, str2, str3, str4, AvEffect.a0.b});
        }
    }

    /* compiled from: OperatingExporter.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9858a;

        static {
            int[] iArr = new int[CommandFormat.values().length];
            try {
                iArr[CommandFormat.JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CommandFormat.XML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CommandFormat.PROTOBUF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9858a = iArr;
        }
    }
}
