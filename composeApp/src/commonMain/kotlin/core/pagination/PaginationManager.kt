package core.pagination

const val DEFAULT_PAGE_SIZE = 30

const val DEFAULT_PAGINATION_OFFSET_TRIGGER = 2

const val NO_OFFSET_TRIGGER = 0

interface PaginationManager {
    val isFirstPage: Boolean
    val isNextPageAvailable: Boolean
    val paginationOffsetTrigger: Int
    var currentPage: Int

    fun reset()
    fun handle(pageNumber: Int, responseSize: Int)
}


internal class PaginationManagerImpl : PaginationManager {

    override var currentPage = 0 * DEFAULT_PAGE_SIZE
    private var shouldShowNextPage: Boolean = true

    override val isFirstPage: Boolean
        get() = currentPage == 0
    override val isNextPageAvailable: Boolean
        get() = shouldShowNextPage
    override val paginationOffsetTrigger: Int
        get() = DEFAULT_PAGINATION_OFFSET_TRIGGER

    override fun reset() {
        currentPage = 0
        shouldShowNextPage = true
    }

    override fun handle(pageNumber: Int, responseSize: Int) {
        if (responseSize < DEFAULT_PAGE_SIZE) {
            shouldShowNextPage = false
        } else {
            currentPage = (pageNumber + 1) * DEFAULT_PAGE_SIZE
            shouldShowNextPage = true
        }
    }

}