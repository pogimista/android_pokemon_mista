package com.mista.template.project.session

interface CacheWrapper<T> {
    var value: T?
    fun clear()
}
