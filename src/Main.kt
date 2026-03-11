//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Comment(
    val userId: Int,
    val message: String
)

fun main() {

    //varaible
    val comments: List<Comment> = listOf(
        Comment(5241, "abdel"),
        Comment(6624, "Like it"),
        Comment(5224, "What’s going on?"),
        Comment(9001, "Check out my website"),
        Comment(8818, "Hello everyone :)")
    )
//block
    //
    val blockedUserIds: Set<Int> = setOf(5224, 9001)

    // user
    val userIdToRelation: Map<Int, String> = mapOf(
        5241 to "Friend",
        6624 to "Work Colleague"
    )


    for (comment in comments) {


        if (comment.userId !in blockedUserIds) {


            val relation: String = userIdToRelation[comment.userId] ?: "unknown"


            println("Comment ${comment.message} from $relation")
        }
    }
}