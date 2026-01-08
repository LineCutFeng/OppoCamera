package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.IdRes;
import androidx.annotation.VisibleForTesting;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.aiunit.vision.is6;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.menu.EditorMenuAdapter;
import com.oplus.gallery.videoeditorpage.video.business.menu.EditorMenuUIController;
import com.oplus.gallery.videoeditorpage.video.business.menu.b;
import com.oplus.gallery.videoeditorpage.widget.BottomActionBar;
import java.util.HashMap;
import java.util.List;
import java.util.Stack;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorStateManager.java */
/* loaded from: classes11.dex */
public final class is6 implements BottomActionBar.a {
    @VisibleForTesting(otherwise = 2)

    /* renamed from: a  reason: collision with root package name */
    public com.oplus.gallery.videoeditorpage.video.business.menu.b f5618a;
    public final Context c;
    public a e;
    public b f;
    public yma g;
    @VisibleForTesting(otherwise = 2)
    public final Stack<ee6> b = new Stack<>();
    public boolean d = false;

    /* compiled from: EditorStateManager.java */
    /* loaded from: classes11.dex */
    public interface a {
    }

    /* compiled from: EditorStateManager.java */
    /* loaded from: classes11.dex */
    public interface b {
    }

    public is6(Context context) {
        this.c = context;
    }

    public final void a(ee6 ee6) {
        boolean z;
        boolean z2;
        ee6 d = d();
        if (ee6 == null) {
            kg8.G(3, "EditorStateManager", "[changeState] state is null, return topState");
        } else if (d == null || !d.equals(ee6)) {
            kg8.b("EditorStateManager", 3, "[changeState] state: " + ee6 + ", topState: " + d);
            boolean z3 = false;
            if (d != null) {
                if (!d.c0() || !ee6.c0()) {
                    d.n0(false);
                } else {
                    d.R();
                    this.b.pop();
                }
                if (ee6 instanceof du6) {
                    z = ((du6) ee6).R0();
                } else {
                    z = true;
                }
                if ((!d.c0() || ee6.c0()) && !ee6.e0()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                com.oplus.gallery.videoeditorpage.video.business.menu.b bVar = this.f5618a;
                if (bVar != null && z2 && z) {
                    bVar.n0(false);
                }
            }
            Context context = this.c;
            if (context instanceof zr6) {
                ((zr6) context).r(ee6, d);
            }
            yma yma = this.g;
            as6 as6 = new Function0(ee6) { // from class: com.oplus.aiunit.vision.as6
                public final /* synthetic */ ee6 b;

                {
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    is6 is6 = is6.this;
                    is6.getClass();
                    ee6 ee62 = this.b;
                    ee62.P();
                    is6.b.push(ee62);
                    if (is6.d) {
                        ee62.q0(false);
                        if (((vy0) is6.g).f11466a) {
                            cz0.e();
                        }
                    }
                    T t = ee62.f3646a;
                    if (t != 0) {
                        kg8.e("EditorBaseUIController", "setActionItemClickListener, mBottomActionBar = " + t.g, null);
                        BottomActionBar bottomActionBar = t.g;
                        if (bottomActionBar != null) {
                            bottomActionBar.setItemClickListener(is6);
                        }
                    }
                    is6.f(ee62);
                    is6.a aVar = is6.e;
                    if (aVar != null) {
                        ((EditorActivity) aVar).p0();
                    }
                    return null;
                }
            };
            vy0 vy0 = (vy0) yma;
            vy0.getClass();
            Intrinsics.checkNotNullParameter(ee6, "newState");
            Intrinsics.checkNotNullParameter(as6, "func");
            if (d == null || ee6.e0()) {
                vy0.f11466a = false;
                HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap = cz0.f3051a;
                cz0.a(new sy0(as6));
                Boolean bool = Boolean.FALSE;
                cz0.f(new Pair(bool, bool), new Pair(bool, bool), false);
            } else if (d.e0()) {
                vy0.f11466a = true;
                cz0.c.clear();
                cz0.i.clear();
                as6.invoke();
            } else {
                vy0.f11466a = true;
                HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap2 = cz0.f3051a;
                cz0.a(new ty0(as6));
                if (d.W().m) {
                    z3 = true;
                }
                cz0.f(new Pair(Boolean.valueOf(z3), Boolean.valueOf(ee6.W().m)), new Pair(Boolean.valueOf(d.d0()), Boolean.valueOf(ee6.d0())), true);
            }
        } else {
            kg8.G(3, "EditorStateManager", "[changeState] state is same topState, return topState");
        }
    }

    public final void b(ee6 ee6) {
        boolean z;
        boolean z2;
        boolean z3;
        ee6 ee62 = null;
        kg8.e("EditorStateManager", "finish, state = " + ee6, null);
        if (ee6 == null) {
            kg8.K("EditorStateManager", "finish, null editor state!", null);
            return;
        }
        com.oplus.gallery.videoeditorpage.video.business.menu.b bVar = this.f5618a;
        Stack<ee6> stack = this.b;
        if (bVar == null || !stack.empty()) {
            z = false;
        } else {
            z = true;
        }
        nl.f("finish, isNeedFinishActivity: ", z, "EditorStateManager", null);
        Context context = this.c;
        if (z) {
            ee6.n0(false);
            ee6.R();
            com.oplus.gallery.videoeditorpage.video.business.menu.b bVar2 = this.f5618a;
            if (bVar2 != null) {
                bVar2.R();
            }
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
        } else {
            ee6 d = d();
            StringBuilder sb = new StringBuilder("finish, topState null: ");
            if (d == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            k3c.a(sb, z2, "EditorStateManager", null);
            if (d == null) {
                ee6.R();
            } else if (ee6.j) {
                ee62 = d;
            } else {
                if (ee6 != d) {
                    kg8.K("EditorStateManager", "The editor state to be finished is not at the top of the stack: " + ee6 + ", topState: " + d, null);
                }
                if (!stack.isEmpty()) {
                    stack.pop();
                }
                StringBuilder sb2 = new StringBuilder("finish, editorState = ");
                sb2.append(ee6);
                sb2.append(", stack size = ");
                sb2.append(stack.size());
                sb2.append(",mPreviewState is null: ");
                if (this.f5618a == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                sb2.append(z3);
                kg8.e("EditorStateManager", sb2.toString(), null);
                ee6.R();
                if (!stack.isEmpty()) {
                    ee62 = stack.peek();
                    if (context instanceof zr6) {
                        ((zr6) context).n();
                    }
                    yma yma = this.g;
                    cs6 cs6 = new Function0(ee62) { // from class: com.oplus.aiunit.vision.cs6
                        public final /* synthetic */ ee6 b;

                        {
                            this.b = r2;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            is6 is6 = is6.this;
                            b bVar3 = is6.f5618a;
                            ee6 ee63 = this.b;
                            if (bVar3 != null && ee63.c0()) {
                                is6.f5618a.q0(false);
                            }
                            ee63.q0(false);
                            return null;
                        }
                    };
                    ((vy0) yma).getClass();
                    Intrinsics.checkNotNullParameter(ee62, "state");
                    Intrinsics.checkNotNullParameter(cs6, "func");
                    HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap = cz0.f3051a;
                    cz0.a(new uy0(cs6));
                    Pair pair = new Pair(Boolean.valueOf(ee62.W().m), Boolean.TRUE);
                    Boolean bool = Boolean.FALSE;
                    cz0.f(pair, new Pair(bool, bool), true);
                } else {
                    com.oplus.gallery.videoeditorpage.video.business.menu.b bVar3 = this.f5618a;
                    if (bVar3 != null) {
                        bVar3.q0(false);
                    }
                }
            }
        }
        f(ee62);
        a aVar = this.e;
        if (aVar != null) {
            ((EditorActivity) aVar).p0();
        }
    }

    public final void c(ee6 ee6) {
        kg8.d("EditorStateManager", "finish, state = " + ee6);
        if (ee6 == null) {
            kg8.I("EditorStateManager", "finish, null editor state!");
            return;
        }
        Context context = this.c;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
        ee6.n0(false);
        ee6.R();
    }

    public final ee6 d() {
        Stack<ee6> stack = this.b;
        if (stack.isEmpty()) {
            return null;
        }
        return stack.peek();
    }

    public final void e(@IdRes int i) {
        T t;
        com.oplus.gallery.videoeditorpage.video.business.menu.b bVar = this.f5618a;
        if (bVar != null && (t = bVar.f3646a) != 0) {
            EditorMenuUIController editorMenuUIController = (EditorMenuUIController) t;
            EditorMenuAdapter editorMenuAdapter = editorMenuUIController.t;
            if (editorMenuAdapter != null) {
                List<qqa> currentList = editorMenuAdapter.getCurrentList();
                if (currentList != null) {
                    int size = currentList.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size) {
                            qqa qqa = currentList.get(i2);
                            if (qqa != null && qqa.f7718a == i) {
                                EditorMenuAdapter editorMenuAdapter2 = editorMenuUIController.t;
                                int i3 = editorMenuAdapter2.c;
                                editorMenuAdapter2.c = i2;
                                editorMenuAdapter2.notifyItemChanged(i3);
                                editorMenuAdapter2.notifyItemChanged(editorMenuAdapter2.c);
                                break;
                            }
                            i2++;
                        } else {
                            break;
                        }
                    }
                } else {
                    kg8.l("EditorMenuUIController", 3, "selectItem,list IS NULL", null);
                }
            }
            bVar.z0(i, "CLIP_STRONG_STATE_FLAG");
        }
    }

    public final void f(ee6 ee6) {
        d6a d6a;
        com.oplus.gallery.videoeditorpage.video.business.menu.b bVar = this.f5618a;
        if (bVar == null || bVar.h == null || ee6 == null) {
            kg8.j(3, "EditorStateManager", "[switchEnginePlaybackVideoClipMode] mMenuState is null or state is null or getEnginePlayingTimeManager is null");
            return;
        }
        if (ee6.X() == PageLevelEnum.PAGE_LEVEL_SECOND) {
            d6a = ee6.Z();
        } else {
            d6a = null;
        }
        this.f5618a.h.c(ee6.b0(), d6a);
    }
}
