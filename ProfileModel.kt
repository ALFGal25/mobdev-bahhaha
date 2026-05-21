package com.example.medremind.profile

import android.content.Context
import com.example.medremind.utils.SessionManager

class ProfileModel(private val context: Context) : ProfileContract.Model {

    private val session = SessionManager(context)

    override fun getUserName(): String = session.getUserName()

    override fun getUserEmail(): String = session.getUserEmail()

    override fun getLinkedCaregiver(): String = session.getCaregiver()

    override fun logout() {
        session.clearSession()
    }
}