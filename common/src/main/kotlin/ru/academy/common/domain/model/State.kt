package ru.academy.common.domain.model

sealed class State(open val msg: String) {
    abstract fun changeMsg(newMsg: String): State

    data class Initial(override var msg: String) : State(msg) {
        override fun changeMsg(newMsg: String): State {
            return Initial(newMsg)
        }
    }

    data class Success(override var msg: String) : State(msg) {
        override fun changeMsg(newMsg: String): State {
            return Success(newMsg)
        }
    }

    data class Failure(override var msg: String) : State(msg) {
        override fun changeMsg(newMsg: String): State {
            return Failure(newMsg)
        }
    }

    data class InProgress(override var msg: String) : State(msg) {
        override fun changeMsg(newMsg: String): State {
            return InProgress(newMsg)
        }
    }
}
