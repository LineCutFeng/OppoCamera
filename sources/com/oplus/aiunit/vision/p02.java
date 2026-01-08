package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.d4a;
import com.oplus.aiunit.vision.q02;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class p02 implements d4a.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q02 f8293a;

    public /* synthetic */ p02(q02 q02) {
        this.f8293a = q02;
    }

    @Override // com.oplus.aiunit.vision.d4a.a
    public final void a(Object obj, String str) {
        Object obj2;
        Float f;
        Object obj3;
        boolean z;
        Map map;
        String str2;
        Integer num;
        rz1 rz1;
        q02 q02 = this.f8293a;
        Intrinsics.checkNotNullParameter(q02, "this$0");
        Intrinsics.checkNotNullParameter(str, "key");
        kg8.c("BeautyVM", 3, new q02.i(str, obj));
        String str3 = null;
        Boolean bool = null;
        if (Intrinsics.areEqual(str, Const.KEY_BEAUTY_RESPONSE_RESULT)) {
            q02.getClass();
            if (obj instanceof Map) {
                map = (Map) obj;
            } else {
                map = null;
            }
            if (map == null) {
                kg8.s("BeautyVM", 3, null, w02.INSTANCE, 4);
                return;
            }
            Object obj4 = map.get(Const.KEY_BEAUTY_RESPONSE_CMD);
            if (obj4 instanceof String) {
                str2 = (String) obj4;
            } else {
                str2 = null;
            }
            Object obj5 = map.get(Const.KEY_BEAUTY_RESPONSE_CODE);
            if (obj5 instanceof Integer) {
                num = (Integer) obj5;
            } else {
                num = null;
            }
            kg8.c("BeautyVM", 3, new s02(str2, num));
            if (str2 == null || num == null) {
                kg8.s("BeautyVM", 3, null, t02.INSTANCE, 4);
            } else if (Intrinsics.areEqual(str2, "cmd_face_detection")) {
                Object obj6 = map.get(Const.KEY_BEAUTY_RESPONSE_HAS_FACE);
                if (obj6 instanceof Boolean) {
                    bool = (Boolean) obj6;
                }
                kg8.c("BeautyVM", 3, new u02(bool));
            } else if (Intrinsics.areEqual(str2, Const.IPU_BEAUTY_CMD_RENDER)) {
                Object obj7 = map.get(Const.IPU_BEAUTY_EFFECT_SELECT_TYPE);
                if (obj7 instanceof String) {
                    str3 = (String) obj7;
                }
                int intValue = num.intValue();
                kg8.c("BeautyVM", 3, new r02(intValue));
                if (intValue == 0 && (rz1 = q02.h) != null) {
                    q02.x(str3, false, rz1);
                }
            } else {
                kg8.s("BeautyVM", 3, null, v02.INSTANCE, 4);
            }
        } else {
            Iterator<T> it = q02.g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (Intrinsics.areEqual(str, ((rz1) obj2).a())) {
                    break;
                }
            }
            rz1 rz12 = (rz1) obj2;
            if (rz12 != null) {
                if (obj instanceof Float) {
                    f = (Float) obj;
                } else {
                    f = null;
                }
                if (f != null) {
                    int floatValue = (int) f.floatValue();
                    int i = rz12.c;
                    if (i == floatValue) {
                        kg8.c("BeautyVM", 3, q02.j.INSTANCE);
                        return;
                    }
                    kg8.c("BeautyVM", 3, new q02.k(str, floatValue, rz12));
                    rz12.c = floatValue;
                    rz12.b = floatValue;
                    List<sl6> r = q02.r();
                    Iterator<T> it2 = r.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj3 = null;
                            break;
                        }
                        obj3 = it2.next();
                        if (rz12.f9699a == ((sl6) obj3).getViewId()) {
                            z = true;
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (z) {
                            break;
                        }
                    }
                    sl6 sl6 = (sl6) obj3;
                    if (sl6 != null) {
                        sl6.setDisableStyle(false);
                        float f2 = (float) q02.j;
                        sl6.setLoadProgress(((float) floatValue) / f2);
                        sl6.setOldLoadProgress(((float) i) / f2);
                        Job unused = BuildersKt__Builders_commonKt.launch$default(q02, tfj.i(Dispatchers.INSTANCE), null, new q02.l(q02, r.indexOf(sl6), null), 2, null);
                    }
                }
            }
        }
    }
}
