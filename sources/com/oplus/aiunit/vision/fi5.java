package com.oplus.aiunit.vision;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: DictSegment.java */
/* loaded from: classes8.dex */
public final class fi5 implements Comparable<fi5> {
    public static final HashSet f = new HashSet(16, 0.95f);

    /* renamed from: a  reason: collision with root package name */
    public volatile fi5[] f4151a;
    public volatile HashMap b;
    public final Character c;
    public int d = 0;
    public int e = 0;

    public fi5(Character ch) {
        if (ch != null) {
            this.c = ch;
            return;
        }
        throw new IllegalArgumentException("nodeChar cannot be empty");
    }

    public final synchronized void a(char[] cArr, int i, int i2) {
        Character valueOf = Character.valueOf(cArr[i]);
        HashSet hashSet = f;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(valueOf);
        }
        fi5 b = b(valueOf);
        if (b != null) {
            if (i2 > 1) {
                b.a(cArr, i + 1, i2 - 1);
            } else if (i2 == 1) {
                b.e = 1;
            }
        }
    }

    public final fi5 b(Character ch) {
        fi5 fi5;
        if (this.d <= 3) {
            if (this.f4151a == null) {
                synchronized (this) {
                    if (this.f4151a == null) {
                        this.f4151a = new fi5[3];
                    }
                }
            }
            fi5[] fi5Arr = this.f4151a;
            fi5 fi52 = new fi5(ch);
            int binarySearch = Arrays.binarySearch(fi5Arr, 0, this.d, fi52);
            if (binarySearch >= 0) {
                fi5 = fi5Arr[binarySearch];
            } else {
                fi5 = null;
            }
            if (fi5 != null) {
                return fi5;
            }
            int i = this.d;
            if (i < 3) {
                fi5Arr[i] = fi52;
                int i2 = i + 1;
                this.d = i2;
                Arrays.sort(fi5Arr, 0, i2);
                return fi52;
            }
            if (this.b == null) {
                synchronized (this) {
                    if (this.b == null) {
                        this.b = new HashMap(6, 0.8f);
                    }
                }
            }
            HashMap hashMap = this.b;
            for (fi5 fi53 : fi5Arr) {
                if (fi53 != null) {
                    hashMap.put(fi53.c, fi53);
                }
            }
            hashMap.put(ch, fi52);
            this.d++;
            this.f4151a = null;
            return fi52;
        }
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.b = new HashMap(6, 0.8f);
                }
            }
        }
        HashMap hashMap2 = this.b;
        fi5 fi54 = (fi5) hashMap2.get(ch);
        if (fi54 != null) {
            return fi54;
        }
        fi5 fi55 = new fi5(ch);
        hashMap2.put(ch, fi55);
        this.d++;
        return fi55;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(fi5 fi5) {
        return this.c.compareTo(fi5.c);
    }

    public final iz9 d(char[] cArr, int i, int i2, iz9 iz9) {
        fi5 fi5;
        boolean z = false;
        if (iz9 == null) {
            iz9 = new iz9();
            iz9.c = i;
        } else {
            iz9.f5693a = 0;
        }
        Character valueOf = Character.valueOf(cArr[i]);
        if (this.f4151a != null) {
            int binarySearch = Arrays.binarySearch(this.f4151a, 0, this.d, new fi5(valueOf));
            if (binarySearch >= 0) {
                fi5 = this.f4151a[binarySearch];
            }
            fi5 = null;
        } else {
            if (this.b != null) {
                fi5 = (fi5) this.b.get(valueOf);
            }
            fi5 = null;
        }
        if (fi5 != null) {
            if (i2 > 1) {
                return fi5.d(cArr, i + 1, i2 - 1, iz9);
            }
            if (i2 == 1) {
                if (fi5.e == 1) {
                    iz9.f5693a |= 1;
                }
                if (fi5.d > 0) {
                    z = true;
                }
                if (z) {
                    iz9.f5693a |= 2;
                    iz9.b = fi5;
                }
            }
        }
        return iz9;
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof fi5) || this.c.compareTo(((fi5) obj).c) != 0) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        return -1;
    }
}
