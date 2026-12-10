package com.example.yng_apparel.ui.account;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.yng_apparel.R;
import com.example.yng_apparel.databinding.ContentHelpBinding;
import com.example.yng_apparel.databinding.ItemFaqBinding;
import com.example.yng_apparel.ui.common.ScreenActivity;

public class HelpActivity extends ScreenActivity {
    private ContentHelpBinding binding;

    @Override
    protected int titleRes() {
        return R.string.help_title;
    }

    @Override
    protected View onCreateContent(@NonNull LayoutInflater inflater, @NonNull ViewGroup parent) {
        binding = ContentHelpBinding.inflate(inflater, parent, false);
        return binding.getRoot();
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showFaq();
        binding.btnContact.setOnClickListener(v -> sendEmail());
    }

    private void showFaq() {
        String[] questions = getResources().getStringArray(R.array.help_questions);
        String[] answers = getResources().getStringArray(R.array.help_answers);

        for (int i = 0; i < questions.length; i++) {
            ItemFaqBinding item = ItemFaqBinding.inflate(getLayoutInflater(), binding.faqContainer, false);
            item.question.setText(questions[i]);
            item.answer.setText(answers[i]);
            item.getRoot().setOnClickListener(v -> {
                boolean open = item.answer.getVisibility() == View.VISIBLE;
                item.answer.setVisibility(open ? View.GONE : View.VISIBLE);
            });
            binding.faqContainer.addView(item.getRoot());
        }
    }

    private void sendEmail() {
        Intent intent = new Intent(Intent.ACTION_SENDTO,
                Uri.parse("mailto:" + getString(R.string.help_email)))
                .putExtra(Intent.EXTRA_SUBJECT, getString(R.string.help_email_subject));
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            showToast(R.string.help_no_mail_app);
        }
    }
}