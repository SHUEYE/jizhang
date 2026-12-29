package com.ledger.jz.setting.export.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.f;
import com.ledger.jz.core.db.h;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.databinding.ImportDetailTypeDialogBinding;
import com.ledger.jz.detail.selector.TypeSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapDialogFragment;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.ImportTypeMapEntity;
import com.ledger.jz.entity.ImportTypeMapEntity_;
import com.ledger.jz.entity.TypeEntity;
import com.hjq.toast.Toaster;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToOne;
import java.util.List;
import com.ledger.jz.core.util.c;
import v2.a;
import v4.b;

/* JADX INFO: loaded from: classes3.dex */
public class ImportTypeDialog extends SelectDialogWrapDialogFragment {
    public ImportDetailTypeDialogBinding mBinding;
    public DetailEntity mDetailEntity;
    public int mInitTypePosition = 0;
    public a mListener;
    public List<TypeEntity> mTypeEntityList;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void save() {
        if (this.mDetailEntity.type.getTarget() == null || this.mDetailEntity.itemType.getTarget() == null || getString(com.ledger.jz.R.string.auto_item_type).contentEquals(this.mBinding.tvType.getText())) {
            Toaster.show(com.ledger.jz.R.string.new_detail_tip_type_error);
            return;
        }
        boolean zIsChecked = this.mBinding.ckb.isChecked();
        if (zIsChecked) {
            QueryBuilder queryBuilderL = h.n(ImportTypeMapEntity.class).l();
            queryBuilderL.equal(ImportTypeMapEntity_.text, this.mDetailEntity.itemTypeName, QueryBuilder.StringOrder.CASE_SENSITIVE);
            queryBuilderL.equal(ImportTypeMapEntity_.detailType, this.mDetailEntity.detailType);
            queryBuilderL.equal(ImportTypeMapEntity_.bookId, this.mDetailEntity.accountBook.getTarget().id);
            Query queryD = queryBuilderL.build();
            ImportTypeMapEntity importTypeMapEntity = (ImportTypeMapEntity) queryD.findFirst();
            queryD.close();
            if (importTypeMapEntity == null) {
                DetailEntity detailEntity = this.mDetailEntity;
                String str = detailEntity.itemTypeName;
                long j3 = detailEntity.accountBook.getTarget().id;
                DetailEntity detailEntity2 = this.mDetailEntity;
                importTypeMapEntity = new ImportTypeMapEntity(str, j3, detailEntity2.detailType, detailEntity2.itemType.getTarget());
            } else {
                importTypeMapEntity.itemType.setTarget(this.mDetailEntity.itemType.getTarget());
            }
            h.n(ImportTypeMapEntity.class).j(importTypeMapEntity);
        }
        a aVar = this.mListener;
        if (aVar != null) {
            aVar.l(zIsChecked ? 1 : 0, 0);
        }
        dismiss();
    }

    public static void showDialog(XXBaseActivity<?> xXBaseActivity, DetailEntity detailEntity, a aVar) {
        ImportTypeDialog importTypeDialog = new ImportTypeDialog();
        importTypeDialog.mListener = aVar;
        importTypeDialog.mDetailEntity = detailEntity;
        importTypeDialog.show(xXBaseActivity.getSupportFragmentManager(), "type_dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTypeList() {
        ToOne<TypeEntity> toOne = this.mDetailEntity.type;
        long j3 = (toOne == null || toOne.getTarget() == null) ? -1L : this.mDetailEntity.type.getTarget().id;
        Context context = getContext();
        DetailEntity detailEntity = this.mDetailEntity;
        this.mSelectDialog = TypeSelectDialog.showDialog(context, detailEntity.detailType, detailEntity.accountBook.getTarget().id, j3, new l5.a(15, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateText() {
        if (this.mDetailEntity.itemType.getTarget() == null || this.mDetailEntity.type.getTarget() == null) {
            this.mBinding.tvType.setText(com.ledger.jz.R.string.new_detail_no_type);
            this.mBinding.tvType.setTextColor(c.g(getContext()));
            return;
        }
        this.mBinding.tvType.setTextColor(c.i(getContext()));
        StringBuilder sbW = f.w(this.mDetailEntity.type.getTarget().name, "-");
        sbW.append(this.mDetailEntity.itemType.getTarget().name);
        this.mBinding.tvType.setText(sbW.toString());
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        ImportDetailTypeDialogBinding importDetailTypeDialogBindingInflate = ImportDetailTypeDialogBinding.inflate(layoutInflater, viewGroup, false);
        this.mBinding = importDetailTypeDialogBindingInflate;
        return importDetailTypeDialogBindingInflate.getRoot();
    }
    public void initView(View view, BaseViewModel baseViewModel) {
        int i10 = 0;
        int i11 = 1;
        DetailEntity detailEntity = this.mDetailEntity;
        if (detailEntity == null) {
            dismiss();
            return;
        }
        this.mBinding.tvTitle.setText(getString(com.ledger.jz.R.string.import_type, detailEntity.itemTypeName));
        TextView textView = this.mBinding.tvRemark;
        String str = this.mDetailEntity.remark;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        updateText();
        this.mBinding.btnCancel.setOnClickListener(new b(this, i10));
        this.mBinding.btnSave.setOnClickListener(new b(this, i11));
        this.mBinding.layoutType.setOnClickListener(new b(this, 2));
    }
}
