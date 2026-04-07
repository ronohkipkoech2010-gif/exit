fun main() {
   for(i in 130 downTo 0){
       if (i == 130){
           println ("An infinite loop has occurred..")
       }
       if (i in 2..129){
        continue
       }
       if (i==1){
           println ("An error has occurred..")
       }
       if (i==0){
           println ("The program has executed successfully..")
       }
       println("i=$i")
   }
}
