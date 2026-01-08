package com.oplus.gallery.concisephotopage.ui.section.masktips;

import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.concisephotopage.ui.section.masktips.PhotoConciseMaskTipsSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoConciseMaskTipsSection.kt */
@SourceDebugExtension({"SMAP\nPhotoConciseMaskTipsSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoConciseMaskTipsSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/masktips/PhotoConciseMaskTipsSection$permissionDialogStateListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,423:1\n1#2:424\n*E\n"})
/* loaded from: classes8.dex */
public final class b implements CTAHelper.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoConciseMaskTipsSection f13896a;

    /* compiled from: PhotoConciseMaskTipsSection.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDismiss]";
        }
    }

    /* compiled from: PhotoConciseMaskTipsSection.kt */
    /* renamed from: com.oplus.gallery.concisephotopage.ui.section.masktips.b$b  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0755b extends Lambda implements Function0<String> {
        public static final C0755b INSTANCE = new C0755b();

        public C0755b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDismiss] have no maskTipsMessenger";
        }
    }

    /* compiled from: PhotoConciseMaskTipsSection.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onShow]";
        }
    }

    /* compiled from: PhotoConciseMaskTipsSection.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onShow] have no maskTipsMessenger";
        }
    }

    public b(PhotoConciseMaskTipsSection photoConciseMaskTipsSection) {
        this.f13896a = photoConciseMaskTipsSection;
    }

    @Override // com.oplus.gallery.basebiz.permission.helper.CTAHelper.b
    public final void onDismiss() {
        Unit unit;
        kg8.i("PhotoConciseMaskTipsSection", a.INSTANCE, 2);
        PhotoConciseMaskTipsSection.TipsStyle tipsStyle = PhotoConciseMaskTipsSection.TipsStyle.Default;
        PhotoConciseMaskTipsSection photoConciseMaskTipsSection = this.f13896a;
        photoConciseMaskTipsSection.d = tipsStyle;
        if (photoConciseMaskTipsSection.h != null) {
            photoConciseMaskTipsSection.a0();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.i("PhotoConciseMaskTipsSection", C0755b.INSTANCE, 2);
        }
    }

    @Override // com.oplus.gallery.basebiz.permission.helper.CTAHelper.b
    public final void onShow() {
        Unit unit;
        kg8.i("PhotoConciseMaskTipsSection", c.INSTANCE, 2);
        PhotoConciseMaskTipsSection.TipsStyle tipsStyle = PhotoConciseMaskTipsSection.TipsStyle.NoPermission;
        PhotoConciseMaskTipsSection photoConciseMaskTipsSection = this.f13896a;
        photoConciseMaskTipsSection.d = tipsStyle;
        if (photoConciseMaskTipsSection.h != null) {
            photoConciseMaskTipsSection.a0();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.i("PhotoConciseMaskTipsSection", d.INSTANCE, 2);
        }
    }
}
