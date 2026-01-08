package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.oplus.aiunit.vision.q93;
import com.oplus.dmp.sdk.search.bean.Operand;
import com.oplus.dmp.sdk.search.bean.Operator;
import java.util.ArrayList;
import java.util.Iterator;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes5.dex */
public class ExprBuilder<ExprOperator extends Operator, ExprOperand extends Operand> {
    @NonNull
    public ArrayList<? super Symbol> mExpr = new ArrayList<>();

    public ExprBuilder(ExprOperand exproperand) {
        addOperand(exproperand);
    }

    public ExprBuilder<ExprOperator, ExprOperand> addBrackets() {
        this.mExpr.add(RightBracket.INSTANCE);
        this.mExpr.add(0, LeftBracket.INSTANCE);
        return this;
    }

    public ExprBuilder<ExprOperator, ExprOperand> addExpr(ArrayList<? super Symbol> arrayList) {
        Iterator<? super Symbol> it = arrayList.iterator();
        while (it.hasNext()) {
            this.mExpr.add((Symbol) it.next());
        }
        return this;
    }

    public ExprBuilder<ExprOperator, ExprOperand> addLeftBracket() {
        this.mExpr.add(LeftBracket.INSTANCE);
        return this;
    }

    public ExprBuilder<ExprOperator, ExprOperand> addOperand(ExprOperand exproperand) {
        this.mExpr.add(exproperand);
        return this;
    }

    public ExprBuilder<ExprOperator, ExprOperand> addOperator(ExprOperator exproperator) {
        this.mExpr.add(exproperator);
        return this;
    }

    public ExprBuilder<ExprOperator, ExprOperand> addRightBracket() {
        this.mExpr.add(RightBracket.INSTANCE);
        return this;
    }

    public ArrayList<? super Symbol> buildExpr() {
        if (checkExpr()) {
            return this.mExpr;
        }
        throw new IllegalArgumentException("search expr is not a legal infix expression!,Expr = " + this.mExpr);
    }

    public boolean checkExpr() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < this.mExpr.size(); i2++) {
            Object obj = this.mExpr.get(i2);
            if (obj instanceof LeftBracket) {
                i++;
                int i3 = i2 + 1;
                if (i3 >= this.mExpr.size()) {
                    return false;
                }
                Object obj2 = this.mExpr.get(i3);
                if (!(obj2 instanceof Operand) && !(obj2 instanceof LeftBracket)) {
                    return false;
                }
            } else if (obj instanceof RightBracket) {
                i--;
                if (i < 0) {
                    return false;
                }
                Object obj3 = this.mExpr.get(i2 - 1);
                if (!(obj3 instanceof Operand) && !(obj3 instanceof RightBracket)) {
                    return false;
                }
            } else {
                arrayList.add((Symbol) obj);
            }
        }
        if (!(i == 0 && (q93.a(arrayList, 1) instanceof Operand))) {
            return false;
        }
        Iterator it = arrayList.iterator();
        boolean z = true;
        while (it.hasNext()) {
            Object next = it.next();
            if (z) {
                if (!(next instanceof Operand)) {
                    return false;
                }
            } else if (!(next instanceof Operator)) {
                return false;
            }
            z = !z;
        }
        return true;
    }

    public boolean isExprEmpty() {
        return this.mExpr.isEmpty();
    }

    public int size() {
        return this.mExpr.size();
    }

    public ExprBuilder() {
    }
}
