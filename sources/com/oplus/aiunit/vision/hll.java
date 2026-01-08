package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class hll implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5132a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hll(int i, Object obj, Object obj2) {
        this.f5132a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f5132a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ContentValues contentValues = (ContentValues) obj;
                StringBuilder sb = new StringBuilder("updateLocalDir, contains update dirPath=");
                que que = que.b;
                xr4.c(que, (String) obj2, sb, ", dirDisplayName=");
                sb.append(que.a(contentValues.getAsString("_dir_display_name")));
                sb.append(", switchStatus=");
                sb.append(contentValues.getAsString("_switch_state"));
                sb.append(", operation=");
                sb.append(contentValues.getAsString("_operation"));
                return sb.toString();
            default:
                return "[getCovers] mediaInfos size = " + ((xtc) obj2).m.size() + ", covers size = " + ((List) obj).size();
        }
    }
}
