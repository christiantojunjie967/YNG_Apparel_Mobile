package com.example.yng_apparel.ui.account;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.yng_apparel.R;
import com.example.yng_apparel.data.ProfileRepository;
import com.example.yng_apparel.databinding.ContentPersonalInfoBinding;
import com.example.yng_apparel.ui.common.ScreenActivity;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class PersonalInfoActivity extends ScreenActivity {
    private static final String SAVED_FORMAT = "yyyy-MM-dd";
    private static final String SHOWN_FORMAT = "dd/MM/yyyy";

    private ContentPersonalInfoBinding binding;
    @Nullable private Calendar birth; // null = belum diisi

    @Override
    protected int titleRes() {
        return R.string.profile_personal_title;
    }

    @Override
    protected View onCreateContent(@NonNull LayoutInflater inflater, @NonNull ViewGroup parent) {
        binding = ContentPersonalInfoBinding.inflate(inflater, parent, false);
        return binding.getRoot();
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showSavedValues();
        binding.birthValue.setOnClickListener(v -> pickDate());
        binding.btnSave.setOnClickListener(v -> save());
    }

    private void showSavedValues() {
        binding.nameInput.setText(ProfileRepository.getName(this));
        birth = parse(ProfileRepository.getBirth(this));
        showBirth();

        String gender = ProfileRepository.getGender(this);
        for (int i = 0; i < binding.genderGroup.getChildCount(); i++) {
            View option = binding.genderGroup.getChildAt(i);
            if (gender.equals(option.getTag())) ((RadioButton) option).setChecked(true);
        }
    }

    private void pickDate() {
        Calendar start = birth;
        if (start == null) {
            start = Calendar.getInstance();
            start.set(2000, Calendar.JANUARY, 1);
        }
        DatePickerDialog dialog = new DatePickerDialog(this, (picker, year, month, day) -> {
            Calendar picked = Calendar.getInstance();
            picked.clear();
            picked.set(year, month, day);
            birth = picked;
            showBirth();
        }, start.get(Calendar.YEAR), start.get(Calendar.MONTH), start.get(Calendar.DAY_OF_MONTH));
        dialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        dialog.show();
    }

    private void showBirth() {
        binding.birthValue.setText(birth == null ? "" : format(birth, SHOWN_FORMAT));
    }

    private void save() {
        String gender = "";
        int checkedId = binding.genderGroup.getCheckedRadioButtonId();
        if (checkedId != View.NO_ID) {
            gender = String.valueOf(binding.genderGroup.findViewById(checkedId).getTag());
        }
        ProfileRepository.savePersonal(this,
                binding.nameInput.getText().toString().trim(),
                birth == null ? "" : format(birth, SAVED_FORMAT),
                gender);
        showToast(R.string.profile_saved);
        finish();
    }

    private static String format(Calendar calendar, String pattern) {
        return new SimpleDateFormat(pattern, Locale.US).format(calendar.getTime());
    }

    @Nullable
    private static Calendar parse(String saved) {
        if (saved.isEmpty()) return null;
        try {
            Date date = new SimpleDateFormat(SAVED_FORMAT, Locale.US).parse(saved);
            if (date == null) return null;
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            return calendar;
        } catch (ParseException e) {
            return null;
        }
    }
}