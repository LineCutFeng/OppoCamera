package com.coui.appcompat.springchain;

import com.oplus.aiunit.vision.f4l;
import com.oplus.aiunit.vision.h4l;
import com.oplus.aiunit.vision.i4l;
import com.oplus.aiunit.vision.rl2;
import com.oplus.aiunit.vision.t4l;
import com.oplus.aiunit.vision.u4l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes5.dex */
public class COUISpringChain implements t4l {
    private static final int DEFAULT_ATTACHMENT_FRICTION = 10;
    private static final int DEFAULT_ATTACHMENT_TENSION = 70;
    private static final int DEFAULT_MAIN_FRICTION = 6;
    private static final int DEFAULT_MAIN_TENSION = 40;
    private final h4l mAttachmentSpringConfig;
    private int mControlSpringIndex;
    private final CopyOnWriteArrayList<t4l> mListeners;
    private final h4l mMainSpringConfig;
    private final u4l mSpringSystem;
    private final CopyOnWriteArrayList<f4l> mSprings;
    private static final i4l registry = i4l.b;
    private static int id = 0;

    private COUISpringChain(u4l u4l) {
        this(u4l, 40, 6, 70, 10);
    }

    public static COUISpringChain create(u4l u4l) {
        return new COUISpringChain(u4l);
    }

    public COUISpringChain addSpring(t4l t4l) {
        rl2 rl2 = new rl2(this.mSpringSystem);
        rl2.a(this);
        rl2.f(this.mAttachmentSpringConfig);
        rl2.h = 0.1d;
        rl2.i = 0.1d;
        this.mSprings.add(rl2);
        this.mListeners.add(t4l);
        return this;
    }

    public List<t4l> getAllListeners() {
        return this.mListeners;
    }

    public List<f4l> getAllSprings() {
        return this.mSprings;
    }

    public h4l getAttachmentSpringConfig() {
        return this.mAttachmentSpringConfig;
    }

    public f4l getControlSpring() {
        return this.mSprings.get(this.mControlSpringIndex);
    }

    public h4l getMainSpringConfig() {
        return this.mMainSpringConfig;
    }

    @Override // com.oplus.aiunit.vision.t4l
    public void onSpringActivate(f4l f4l) {
        CopyOnWriteArrayList<t4l> copyOnWriteArrayList;
        int indexOf;
        CopyOnWriteArrayList<f4l> copyOnWriteArrayList2 = this.mSprings;
        if (copyOnWriteArrayList2 != null && !copyOnWriteArrayList2.isEmpty() && (copyOnWriteArrayList = this.mListeners) != null && !copyOnWriteArrayList.isEmpty() && (indexOf = this.mSprings.indexOf(f4l)) >= 0 && indexOf < this.mListeners.size()) {
            this.mListeners.get(indexOf).onSpringActivate(f4l);
        }
    }

    @Override // com.oplus.aiunit.vision.t4l
    public void onSpringAtRest(f4l f4l) {
        CopyOnWriteArrayList<t4l> copyOnWriteArrayList;
        int indexOf;
        CopyOnWriteArrayList<f4l> copyOnWriteArrayList2 = this.mSprings;
        if (copyOnWriteArrayList2 != null && !copyOnWriteArrayList2.isEmpty() && (copyOnWriteArrayList = this.mListeners) != null && !copyOnWriteArrayList.isEmpty() && (indexOf = this.mSprings.indexOf(f4l)) >= 0 && indexOf < this.mListeners.size()) {
            this.mListeners.get(indexOf).onSpringAtRest(f4l);
        }
    }

    @Override // com.oplus.aiunit.vision.t4l
    public void onSpringEndStateChange(f4l f4l) {
        CopyOnWriteArrayList<t4l> copyOnWriteArrayList;
        int indexOf;
        CopyOnWriteArrayList<f4l> copyOnWriteArrayList2 = this.mSprings;
        if (copyOnWriteArrayList2 != null && !copyOnWriteArrayList2.isEmpty() && (copyOnWriteArrayList = this.mListeners) != null && !copyOnWriteArrayList.isEmpty() && (indexOf = this.mSprings.indexOf(f4l)) >= 0 && indexOf < this.mListeners.size()) {
            this.mListeners.get(indexOf).onSpringEndStateChange(f4l);
        }
    }

    @Override // com.oplus.aiunit.vision.t4l
    public void onSpringUpdate(f4l f4l) {
        CopyOnWriteArrayList<t4l> copyOnWriteArrayList;
        int indexOf;
        int i;
        int i2;
        CopyOnWriteArrayList<f4l> copyOnWriteArrayList2 = this.mSprings;
        if (copyOnWriteArrayList2 != null && !copyOnWriteArrayList2.isEmpty() && (copyOnWriteArrayList = this.mListeners) != null && !copyOnWriteArrayList.isEmpty() && (indexOf = this.mSprings.indexOf(f4l)) >= 0 && indexOf < this.mListeners.size()) {
            t4l t4l = this.mListeners.get(indexOf);
            int i3 = this.mControlSpringIndex;
            if (indexOf == i3) {
                i = indexOf - 1;
                i2 = indexOf + 1;
            } else if (indexOf < i3) {
                i = indexOf - 1;
                i2 = -1;
            } else {
                i2 = indexOf + 1;
                i = -1;
            }
            if (i2 > -1 && i2 < this.mSprings.size()) {
                this.mSprings.get(i2).e(f4l.c.f3991a);
            }
            if (i > -1 && i < this.mSprings.size()) {
                this.mSprings.get(i).e(f4l.c.f3991a);
            }
            t4l.onSpringUpdate(f4l);
        }
    }

    public COUISpringChain setControlSpringIndex(int i) {
        List list;
        this.mControlSpringIndex = i;
        if (this.mSprings.get(i) == null) {
            return null;
        }
        Collection values = this.mSpringSystem.f5245a.values();
        if (values instanceof List) {
            list = (List) values;
        } else {
            list = new ArrayList(values);
        }
        for (f4l f4l : Collections.unmodifiableList(list)) {
            f4l.f(this.mAttachmentSpringConfig);
        }
        getControlSpring().f(this.mMainSpringConfig);
        return this;
    }

    private COUISpringChain(u4l u4l, int i, int i2, int i3, int i4) {
        this.mListeners = new CopyOnWriteArrayList<>();
        this.mSprings = new CopyOnWriteArrayList<>();
        this.mControlSpringIndex = -1;
        this.mSpringSystem = u4l;
        h4l b = h4l.b((double) i, (double) i2);
        this.mMainSpringConfig = b;
        h4l b2 = h4l.b((double) i3, (double) i4);
        this.mAttachmentSpringConfig = b2;
        i4l i4l = registry;
        StringBuilder sb = new StringBuilder("main spring ");
        int i5 = id;
        id = i5 + 1;
        sb.append(i5);
        i4l.a(b, sb.toString());
        StringBuilder sb2 = new StringBuilder("attachment spring ");
        int i6 = id;
        id = i6 + 1;
        sb2.append(i6);
        i4l.a(b2, sb2.toString());
    }

    public static COUISpringChain create(u4l u4l, int i, int i2, int i3, int i4) {
        return new COUISpringChain(u4l, i, i2, i3, i4);
    }
}
