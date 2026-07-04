package com.mista.template.project.session

class TransientWrapper<T> : CacheWrapper<T> {
    override var value: T? = null

    override fun clear() {
        value = null
    }
}
