package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.coui.appcompat.chip.COUICheckable;
import com.coui.appcompat.chip.COUICheckableGroup;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.google.android.material.search.SearchView;
import com.oplus.aiunit.vision.hs6;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.foundation.ui.systembar.MockNavigationBar;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.input.CharSequenceInputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class tg0 implements s7a, COUICheckable.OnCheckedChangeListener, AccessibilityViewCommand, OnApplyWindowInsetsListener, n2l.a, haa, hs6.b, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10338a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tg0(Object obj, int i) {
        this.f10338a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public void b() {
        k4b.a((IntegratePermissionManager) this.b);
    }

    @Override // com.oplus.aiunit.vision.hs6.b
    public void c() {
        ((no6) this.b).getClass();
    }

    @Override // com.oplus.aiunit.vision.haa
    public boolean check() {
        return jle.t5.invoke$lambda$0((jle) this.b);
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        int i = this.f10338a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Map map = (Map) obj2;
                Void r8 = (Void) obj;
                Intrinsics.checkNotNullParameter(map, "$relativePathMap");
                ArrayList arrayList = new ArrayList();
                if (map.isEmpty()) {
                    kg8.G(3, "AlbumHideOnTimeLinePageHelper", "getContentValuesList, relativePathMap is empty");
                } else {
                    for (Map.Entry entry : map.entrySet()) {
                        int intValue = ((Number) entry.getKey()).intValue();
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : (List) entry.getValue()) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("album_id", Integer.valueOf(intValue));
                            contentValues.put("relative_path", str);
                            arrayList2.add(contentValues);
                        }
                        arrayList.addAll(arrayList2);
                    }
                }
                return (ContentValues[]) arrayList.toArray(new ContentValues[0]);
            default:
                s1j s1j = (s1j) obj2;
                Void r82 = (Void) obj;
                z1j z1j = z1j.f12808a;
                Intrinsics.checkNotNullParameter(s1j, "$entity");
                z1j.f12808a.getClass();
                return z1j.a(s1j);
        }
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public Object get() {
        return CharSequenceInputStream.Builder.b((CharSequenceInputStream.Builder) this.b);
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int i = this.f10338a;
        Object obj = this.b;
        switch (i) {
            case 2:
                return ((SearchView) obj).lambda$setUpStatusBarSpacerInsetListener$5(view, windowInsetsCompat);
            default:
                MockNavigationBar mockNavigationBar = (MockNavigationBar) obj;
                int i2 = MockNavigationBar.d;
                Intrinsics.checkNotNullParameter(mockNavigationBar, "this$0");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
                mockNavigationBar.a(windowInsetsCompat);
                return ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
        }
    }

    @Override // com.coui.appcompat.chip.COUICheckable.OnCheckedChangeListener
    public void onCheckedChanged(Object obj, boolean z) {
        COUICheckableGroup.a((COUICheckableGroup) this.b, (COUICheckable) obj, z);
    }

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        return BottomSheetDragHandleView.c((BottomSheetDragHandleView) this.b, view, commandArguments);
    }
}
